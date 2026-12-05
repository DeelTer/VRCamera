package ru.deelter.vrcamera.client;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import ru.deelter.vrcamera.client.config.CameraConfig;
import ru.deelter.vrcamera.client.config.Pace;
import ru.deelter.vrcamera.client.config.ScreenOutput;
import ru.deelter.vrcamera.client.desktop.CameraTuning;
import ru.deelter.vrcamera.client.desktop.ChromaKey;
import ru.deelter.vrcamera.client.desktop.DesktopCamera;
import ru.deelter.vrcamera.client.desktop.OutputWindow;
import ru.deelter.vrcamera.client.gui.CameraListScreen;
import ru.deelter.vrcamera.client.gui.ClothConfig;
import ru.deelter.vrcamera.client.gui.DebugOverlay;
import ru.deelter.vrcamera.client.gui.PalettesScreen;
import ru.deelter.vrcamera.client.photo.Palettes;
import ru.deelter.vrcamera.client.photo.PhotoAlbum;
import ru.deelter.vrcamera.client.shot.ShotType;

import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.regex.Pattern;

/**
 * The {@code /vrcam} command. Runs on the client only, the server never sees it.
 * <p>
 * Everything the keys and the pause menu buttons do, as text. That makes it usable from the Vivecraft quick commands,
 * which can be bound to controller buttons and are listed in the pause menu.
 */
public final class VrcamCommand {
	private static final int DONE = 1;
	/**
	 * how many cameras of other players were shown before /vrcam others off
	 */
	private static double othersBefore;
	private static final String MAP_PALETTE = "map";
	/**
	 * at the end of the address of /vrcam load: the picture is put in the palette of the player, as a photo is
	 */
	private static final String IN_PALETTE = " true";
	private static final Pattern SET_NAME = Pattern.compile("[A-Za-z0-9_-]{1,24}");

	public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {

		final LiteralArgumentBuilder<FabricClientCommandSource> root = ClientCommandManager.literal("vrcam")
				.executes(context -> status(context.getSource()));

		if (Vr.INSTALLED) {
			VrCommands.register(root);
		}
		root.then(ClientCommandManager.literal("photo").executes(context -> {
			VrcameraClient.takePhoto();
			return DONE;
		}));
		root.then(ClientCommandManager.literal("load")
				.then(ClientCommandManager.argument("address", StringArgumentType.greedyString())
						.suggests(VrcamCommand::suggestInPalette).executes(context -> {
							final FabricClientCommandSource source = context.getSource();
							final String typed = StringArgumentType.getString(context, "address").trim();
							final boolean inPalette = typed.endsWith(IN_PALETTE);
							PhotoAlbum.INSTANCE.loadCustom(inPalette ? typed.substring(0, typed.length() - IN_PALETTE.length()) :
									typed, inPalette, source::sendFeedback);
							return DONE;
						})));
		root.then(ClientCommandManager.literal("palette")
				.executes(context -> palettes(context.getSource()))
				.then(ClientCommandManager.literal("folder").executes(context -> {
					Palettes.openFolder();
					return DONE;
				}))
				.then(ClientCommandManager.literal("add")
						.then(ClientCommandManager.argument("address", StringArgumentType.greedyString())
								.executes(context -> addPalette(context.getSource(),
										StringArgumentType.getString(context, "address")))))
				.then(ClientCommandManager.literal("use").then(ClientCommandManager.argument("name", StringArgumentType.word()).suggests((context, builder) -> {
					builder.suggest(MAP_PALETTE);
					Palettes.names().forEach(builder::suggest);
					return builder.buildFuture();
				}).executes(context -> palette(context.getSource(), StringArgumentType.getString(context, "name"))))));
		root.then(ClientCommandManager.literal("debug").executes(context -> {
			DebugOverlay.toggle();
			return DONE;
		}));
		final LiteralArgumentBuilder<FabricClientCommandSource> pace = ClientCommandManager.literal("pace");
		for (final Pace value : Pace.values()) {
			final String name = value.name().toLowerCase(Locale.ROOT);
			pace.then(ClientCommandManager.literal(name).executes(context -> {
				value.apply(CameraConfig.current());
				CameraConfig.current().save();
				context.getSource().sendFeedback(Component.translatable("vrcamera.command.pace",
						Component.translatable("vrcamera.option.pace." + name)));
				return DONE;
			}));
		}
		root.then(pace);

		final LiteralArgumentBuilder<FabricClientCommandSource> screen = ClientCommandManager.literal("screen");
		for (final DesktopCamera.Mode mode : DesktopCamera.Mode.values()) {
			screen.then(ClientCommandManager.literal(mode.name().toLowerCase(Locale.ROOT)).executes(context -> {
				if (mode != DesktopCamera.Mode.OFF && Vr.isRunning()) {
					context.getSource().sendError(Component.translatable("vrcamera.command.screen.vr"));
					return 0;
				}
				DesktopCamera.INSTANCE.setMode(mode);
				return DONE;
			}));
		}
		for (final ScreenOutput output : ScreenOutput.values()) {

			screen.then(ClientCommandManager.literal(output == ScreenOutput.WINDOW ? "window" : "here").executes(context -> {
				CameraConfig.current().screenOutput = output;
				CameraConfig.current().save();
				context.getSource().sendFeedback(Component.translatable("vrcamera.command.screen." +
						output.name().toLowerCase(Locale.ROOT)));
				return DONE;
			}));
		}
		screen.then(ClientCommandManager.literal("resetwindow").executes(context -> {
			OutputWindow.resetPlace();
			return DONE;
		}));

		screen.then(ClientCommandManager.literal("size")
				.then(ClientCommandManager.literal("auto").executes(context -> outputSize(context.getSource(), 0, 0)))
				.then(ClientCommandManager.argument("width", IntegerArgumentType.integer(320, 7680))
						.then(ClientCommandManager.argument("height", IntegerArgumentType.integer(180, 4320))
								.executes(context -> outputSize(context.getSource(),
										IntegerArgumentType.getInteger(context, "width"),
										IntegerArgumentType.getInteger(context, "height"))))));
		screen.then(ClientCommandManager.literal("fullscreen").executes(context -> {
			OutputWindow.toggleFullscreen();
			return DONE;
		}));
		screen.then(ClientCommandManager.literal("clear").executes(context -> {
			DesktopCamera.INSTANCE.clearCameras();
			return DONE;
		}));
		screen.then(ClientCommandManager.literal("steer").executes(context -> {
			DesktopCamera.INSTANCE.toggleSteering();
			return DONE;
		}));
		root.then(screen);
		root.then(ClientCommandManager.literal("chroma").executes(context -> {
			ChromaKey.set(!ChromaKey.isOn());
			context.getSource().sendFeedback(Component.translatable(
					ChromaKey.isOn() ? "vrcamera.command.chroma.on" : "vrcamera.command.chroma.off"));
			return DONE;
		}));
		root.then(ClientCommandManager.literal("others")
				.then(ClientCommandManager.literal("off").executes(context -> othersCameras(context.getSource(), false)))
				.then(ClientCommandManager.literal("on").executes(context -> othersCameras(context.getSource(), true))));
		root.then(ClientCommandManager.literal("reload").executes(context -> {
			if (Vr.INSTALLED) {
				Vive.reloadConfig();
			} else {
				CameraConfig.reload();
			}
			context.getSource().sendFeedback(Component.translatable("vrcamera.command.reloaded"));
			return DONE;
		}));
		root.then(ClientCommandManager.literal("status").executes(context -> status(context.getSource())));
		root.then(ClientCommandManager.literal("settings").executes(context -> {
			final Minecraft mc = context.getSource().getClient();
			mc.schedule(() -> mc.setScreen(ClothConfig.settings(mc.screen)));
			return DONE;
		}));

		dispatcher.register(root);

		dispatcher.register(ClientCommandManager.literal("cam")
				.then(ClientCommandManager.literal("add").executes(context -> {
					DesktopCamera.INSTANCE.addCamera();
					return DONE;
				}))
				.then(ClientCommandManager.literal("next").executes(context -> {
					DesktopCamera.INSTANCE.nextPoint();
					return DONE;
				}))
				.then(ClientCommandManager.literal("fly").executes(context -> {
					DesktopCamera.INSTANCE.flyToNext();
					return DONE;
				}))
				.then(ClientCommandManager.literal("clear").executes(context -> {
					DesktopCamera.INSTANCE.clearCameras();
					return DONE;
				}))
				.then(ClientCommandManager.literal("toggle").executes(context -> {
					DesktopCamera.INSTANCE.toggle();
					return DONE;
				}))
				.then(shots())
				.then(tune())
				.then(ClientCommandManager.literal("list").executes(context -> {
					final Minecraft mc = context.getSource().getClient();
					mc.schedule(() -> mc.setScreen(new CameraListScreen(null)));
					return DONE;
				}))
				.then(ClientCommandManager.literal("name").then(ClientCommandManager.argument("name", StringArgumentType.word())
						.suggests((context, builder) -> {
							DesktopCamera.INSTANCE.cameraNames().forEach(builder::suggest);
							return builder.buildFuture();
						})
						.executes(context -> rename(context.getSource(), StringArgumentType.getString(context, "name"), null))
						.then(ClientCommandManager.argument("label", StringArgumentType.greedyString()).executes(context ->
								rename(context.getSource(), StringArgumentType.getString(context, "name"),
										StringArgumentType.getString(context, "label"))))))
				.then(ClientCommandManager.literal("manual").executes(context -> manual(context.getSource())))
				.then(ClientCommandManager.literal("set")
						.executes(context -> cameraSet(context.getSource(), ""))
						.then(ClientCommandManager.argument("set", StringArgumentType.word()).suggests((context, builder) -> {
							DesktopCamera.INSTANCE.cameraSets().forEach(builder::suggest);
							return builder.buildFuture();
						}).executes(context -> cameraSet(context.getSource(),
								StringArgumentType.getString(context, "set")))))
				.then(ClientCommandManager.literal("export").executes(context -> {
					if (!DesktopCamera.INSTANCE.exportCameras()) {
						context.getSource().sendError(Component.translatable("vrcamera.command.set.none"));
						return 0;
					}
					return DONE;
				}))
				.then(ClientCommandManager.literal("import")
						.then(ClientCommandManager.argument("set", StringArgumentType.word()).executes(context -> {
							final String set = StringArgumentType.getString(context, "set");
							if (!SET_NAME.matcher(set).matches() || !DesktopCamera.INSTANCE.importCameras(set)) {
								context.getSource().sendError(Component.translatable("vrcamera.command.set.bad"));
								return 0;
							}
							return DONE;
						})))
				.then(player("follow", DesktopCamera.INSTANCE::film))
				.then(player("with", DesktopCamera.INSTANCE::filmWith))
				.then(ClientCommandManager.literal("show").then(ClientCommandManager.argument("name", StringArgumentType.word()).suggests((context, builder) -> {
					DesktopCamera.INSTANCE.cameraNames().forEach(builder::suggest);
					return builder.buildFuture();
				}).executes(context -> {
					final String name = StringArgumentType.getString(context, "name");
					if (!DesktopCamera.INSTANCE.showCamera(name)) {
						context.getSource().sendError(Component.translatable("vrcamera.command.cam.none", name));
						return 0;
					}
					return DONE;
				}))));
	}

	/**
	 * /cam tune: what one free camera does its own way, a zoom, a sway, a tilt. It films from the start right after,
	 * so that one line, bound to a key, gives a take
	 */
	private static LiteralArgumentBuilder<FabricClientCommandSource> tune() {
		final RequiredArgumentBuilder<FabricClientCommandSource, String> camera = ClientCommandManager.argument("name",
				StringArgumentType.word()).suggests((context, builder) -> {
			DesktopCamera.INSTANCE.cameraNames().forEach(builder::suggest);
			return builder.buildFuture();
		}).executes(context -> tuned(context, null, tuning -> {
		}));
		camera.then(ClientCommandManager.literal("zoom")
				.then(ClientCommandManager.literal("off").executes(context -> tuned(context, null, tuning -> {
					tuning.zoomTo = null;
					tuning.zoomSeconds = null;
				})))
				.then(ClientCommandManager.literal("to").then(ClientCommandManager.argument("to", DoubleArgumentType.doubleArg(10, 120))
						.executes(context -> zoomOn(context, null))
						.then(ClientCommandManager.argument("seconds", DoubleArgumentType.doubleArg(0, 600))
								.executes(context -> zoomOn(context,
										DoubleArgumentType.getDouble(context, "seconds"))))))
				.then(ClientCommandManager.argument("from", DoubleArgumentType.doubleArg(10, 120))
						.then(ClientCommandManager.argument("to", DoubleArgumentType.doubleArg(10, 120))
								.executes(context -> zoom(context, null))
								.then(ClientCommandManager.argument("seconds", DoubleArgumentType.doubleArg(0, 600))
										.executes(context -> zoom(context,
												DoubleArgumentType.getDouble(context, "seconds")))))));
		camera.then(ClientCommandManager.literal("loop")
				.then(ClientCommandManager.literal("off").executes(context -> tuned(context, null, tuning -> tuning.zoomLoop = null)))
				.then(ClientCommandManager.literal(CameraTuning.LOOP_SMOOTH).executes(context -> tuned(context, null,
						tuning -> tuning.zoomLoop = CameraTuning.LOOP_SMOOTH)))
				.then(ClientCommandManager.literal(CameraTuning.LOOP_SNAP).executes(context -> tuned(context, null,
						tuning -> tuning.zoomLoop = CameraTuning.LOOP_SNAP))));
		camera.then(ClientCommandManager.literal("fov").then(ClientCommandManager.argument("fov", DoubleArgumentType.doubleArg(10, 120))
				.executes(context -> tuned(context, DoubleArgumentType.getDouble(context, "fov"), tuning -> {
				}))));
		camera.then(ClientCommandManager.literal("shake")
				.then(ClientCommandManager.literal("off").executes(context -> tuned(context, null, tuning -> tuning.shake = null)))
				.then(ClientCommandManager.argument("amount", DoubleArgumentType.doubleArg(0, 1)).executes(context -> tuned(context,
						null, tuning -> tuning.shake = DoubleArgumentType.getDouble(context, "amount")))));
		camera.then(ClientCommandManager.literal("roll").then(ClientCommandManager.argument("degrees", DoubleArgumentType.doubleArg(-180, 180))
				.executes(context -> tuned(context, null, tuning -> {
					final double degrees = DoubleArgumentType.getDouble(context, "degrees");
					tuning.roll = degrees == 0 ? null : degrees;
				}))));
		final LiteralArgumentBuilder<FabricClientCommandSource> shot = ClientCommandManager.literal("shot")
				.then(ClientCommandManager.literal("off").executes(context -> tuned(context, null, tuning -> tuning.setShot(null))));
		for (final ShotType type : CameraTuning.SHOTS) {
			shot.then(ClientCommandManager.literal(name(type)).executes(context -> tuned(context, null,
					tuning -> tuning.setShot(type))));
		}
		camera.then(shot);
		camera.then(choice("gaze", (tuning, value) -> tuning.gaze = value));
		camera.then(choice("chroma", (tuning, value) -> tuning.chroma = value));
		camera.then(ClientCommandManager.literal("reset").executes(context -> tuned(context, null, tuning -> {
			tuning.zoomTo = null;
			tuning.zoomSeconds = null;
			tuning.zoomLoop = null;
			tuning.shake = null;
			tuning.roll = null;
			tuning.gaze = null;
			tuning.chroma = null;
			tuning.shot = null;
		})));
		return ClientCommandManager.literal("tune").then(camera);
	}

	private static int zoom(CommandContext<FabricClientCommandSource> context, Double seconds) {
		return tuned(context, DoubleArgumentType.getDouble(context, "from"), tuning -> {
			tuning.zoomTo = DoubleArgumentType.getDouble(context, "to");
			tuning.zoomSeconds = seconds;
		});
	}

	/**
	 * zooms on from the field of view the camera shows right now, so that a second zoom carries on the first
	 */
	private static int zoomOn(CommandContext<FabricClientCommandSource> context, Double seconds) {
		final String name = StringArgumentType.getString(context, "name");
		return tuned(context, DesktopCamera.INSTANCE.shownFov(name), tuning -> {
			tuning.zoomTo = DoubleArgumentType.getDouble(context, "to");
			tuning.zoomSeconds = seconds;
		});
	}

	/**
	 * @return on, off, or as the settings say
	 */
	private static LiteralArgumentBuilder<FabricClientCommandSource> choice(String name,
			BiConsumer<CameraTuning, Boolean> set) {
		return ClientCommandManager.literal(name)
				.then(ClientCommandManager.literal("on").executes(context -> tuned(context, null, tuning -> set.accept(tuning, true))))
				.then(ClientCommandManager.literal("off").executes(context -> tuned(context, null, tuning -> set.accept(tuning, false))))
				.then(ClientCommandManager.literal("default").executes(context -> tuned(context, null,
						tuning -> set.accept(tuning, null))));
	}

	/**
	 * @param fov field of view the camera gets and zooms from, null to keep its own
	 */
	private static int tuned(CommandContext<FabricClientCommandSource> context, Double fov,
			Consumer<CameraTuning> change) {
		final String name = StringArgumentType.getString(context, "name");
		final CameraTuning tuning = DesktopCamera.INSTANCE.tuning(name);
		if (tuning == null) {
			context.getSource().sendError(Component.translatable("vrcamera.command.cam.none", name));
			return 0;
		}
		change.accept(tuning);
		DesktopCamera.INSTANCE.retuned(name, fov, true);
		return DONE;
	}

	/**
	 * Hides the cameras of the other players and shows them again, as many as before. Only for this player, the
	 * others see theirs as ever
	 */
	private static int othersCameras(FabricClientCommandSource source, boolean shown) {
		final CameraConfig config = CameraConfig.current();
		if (shown) {
			config.othersCameras = othersBefore > 0 ? othersBefore : new CameraConfig().othersCameras;
		} else if (config.othersCameras > 0) {
			othersBefore = config.othersCameras;
			config.othersCameras = 0;
		}
		config.save();
		source.sendFeedback(Component.translatable(shown ? "vrcamera.command.others.on" : "vrcamera.command.others.off"));
		return DONE;
	}

	private static int rename(FabricClientCommandSource source, String name, String label) {
		if (!DesktopCamera.INSTANCE.renameCamera(name, label)) {
			source.sendError(Component.translatable("vrcamera.command.cam.none", name));
			return 0;
		}
		return DONE;
	}

	static String name(Enum<?> value) {
		return value.name().toLowerCase(Locale.ROOT);
	}

	/**
	 * a command that takes the name of a player around, and goes back to no one without a name
	 *
	 * @param pick told the name, or null for no one. False if there is no such player
	 */
	private static LiteralArgumentBuilder<FabricClientCommandSource> player(String name, Predicate<String> pick) {
		return ClientCommandManager.literal(name).executes(context -> {
			pick.test(null);
			return DONE;
		}).then(ClientCommandManager.argument("player", StringArgumentType.word()).suggests((context, builder) -> {
			DesktopCamera.INSTANCE.playersAround().forEach(builder::suggest);
			return builder.buildFuture();
		}).executes(context -> {
			final String player = StringArgumentType.getString(context, "player");
			if (!pick.test(player)) {
				context.getSource().sendError(Component.translatable("vrcamera.command.noplayer", player));
				return 0;
			}
			return DONE;
		}));
	}

	/**
	 * after the address of /vrcam load and a space, offers the word that puts the picture in the palette
	 */
	private static CompletableFuture<Suggestions> suggestInPalette(
			CommandContext<FabricClientCommandSource> context, SuggestionsBuilder builder) {
		final String typed = builder.getRemaining();
		final String word = IN_PALETTE.trim();
		final int space = typed.lastIndexOf(' ');
		if (space <= 0 || typed.indexOf(' ') != space || !word.startsWith(typed.substring(space + 1))) {
			return builder.buildFuture();
		}
		return builder.createOffset(builder.getStart() + space + 1)
				.suggest(word, Component.translatable("vrcamera.command.load.palette"))
				.buildFuture();
	}

	private static int palettes(FabricClientCommandSource source) {
		final Minecraft mc = source.getClient();
		mc.schedule(() -> mc.setScreen(new PalettesScreen(null)));
		return DONE;
	}

	private static int palette(FabricClientCommandSource source, String name) {
		final String picked = name.equals(MAP_PALETTE) ? Palettes.MAP_COLORS : name;
		if (!picked.isEmpty() && !Palettes.names().contains(picked)) {
			source.sendError(Component.translatable("vrcamera.command.palette.unknown", name));
			return 0;
		}
		Palettes.select(picked);
		source.sendFeedback(Component.translatable("vrcamera.command.palette.set", paletteName(picked)));
		return DONE;
	}

	private static int addPalette(FabricClientCommandSource source, String address) {
		source.sendFeedback(Component.translatable("vrcamera.command.palette.loading"));
		Palettes.fetch(address).whenComplete((name, error) -> Minecraft.getInstance().execute(() -> {
			if (error != null) {
				source.sendError(Component.translatable("vrcamera.command.palette.failed"));
				return;
			}
			Palettes.select(name);
			source.sendFeedback(Component.translatable("vrcamera.command.palette.set", paletteName(name)));
		}));
		return DONE;
	}

	private static Component paletteName(String name) {
		return name.isEmpty() ? Component.translatable("vrcamera.option.photoPalette.map") : Component.literal(name);
	}

	private static int status(FabricClientCommandSource source) {
		final boolean onScreen = !Vr.INSTALLED || DesktopCamera.INSTANCE.isOn();
		for (final String line : onScreen ? DesktopCamera.INSTANCE.debugLines() : Vive.debugLines()) {
			source.sendFeedback(Component.literal(line));
		}
		return DONE;
	}

	/**
	 * the shots of the director by name, and the next one of its own choice without one
	 */
	private static LiteralArgumentBuilder<FabricClientCommandSource> shots() {
		final LiteralArgumentBuilder<FabricClientCommandSource> shot = ClientCommandManager.literal("shot").executes(context -> {
			DesktopCamera.INSTANCE.showShot(null);
			return DONE;
		});
		for (final ShotType type : ShotType.values()) {
			shot.then(ClientCommandManager.literal(name(type)).executes(context -> {
				DesktopCamera.INSTANCE.showShot(type);
				return DONE;
			}));
		}
		return shot;
	}

	private static int manual(FabricClientCommandSource source) {
		final CameraConfig config = CameraConfig.current();
		config.directorManual = !config.directorManual;
		config.save();
		source.sendFeedback(Component.translatable(
				config.directorManual ? "vrcamera.command.manual.on" : "vrcamera.command.manual.off"));
		return DONE;
	}

	private static int cameraSet(FabricClientCommandSource source, String set) {
		if (!set.isEmpty() && !SET_NAME.matcher(set).matches()) {
			source.sendError(Component.translatable("vrcamera.command.set.bad"));
			return 0;
		}
		DesktopCamera.INSTANCE.useCameraSet(set);
		return DONE;
	}

	private static int outputSize(FabricClientCommandSource source, int width, int height) {
		final CameraConfig config = CameraConfig.current();
		config.outputWidth = width;
		config.outputHeight = height;
		config.save();
		if (config.hasOutputSize()) {
			OutputWindow.setSize(width, height);
			source.sendFeedback(Component.translatable("vrcamera.command.screen.size", width, height));
		} else {
			source.sendFeedback(Component.translatable("vrcamera.command.screen.size.auto"));
		}
		return DONE;
	}
}
