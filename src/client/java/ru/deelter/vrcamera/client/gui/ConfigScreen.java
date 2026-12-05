package ru.deelter.vrcamera.client.gui;

import me.shedaniel.clothconfig2.api.AbstractConfigListEntry;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import me.shedaniel.clothconfig2.impl.builders.SubCategoryBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import ru.deelter.vrcamera.client.config.*;
import ru.deelter.vrcamera.client.desktop.OutputWindow;
import ru.deelter.vrcamera.client.photo.Palettes;
import ru.deelter.vrcamera.client.shot.ShotType;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Settings screen, built with Cloth Config. Only load this class when Cloth Config is installed.
 */
public final class ConfigScreen {
	private static final int[][] OUTPUT_SIZES = {
			{1280, 720}, {1920, 1080}, {2560, 1440}, {3840, 2160}, {1080, 1920}, {1440, 2560}};
	private final ConfigEntryBuilder entries;

	private ConfigScreen(ConfigEntryBuilder entries) {
		this.entries = entries;
	}

	public static Screen create(Screen parent) {
		final CameraConfig config = CameraConfig.current();
		final CameraConfig defaults = new CameraConfig();
		final Pace pace = config.pace;

		final ConfigBuilder builder = ConfigBuilder.create()
				.setParentScreen(parent)
				.setTitle(Component.translatable("vrcamera.config.title"))
				.setSavingRunnable(() -> {
					if (config.pace != pace) {
						config.pace.apply(config);
					}
					config.save();
				});
		final ConfigScreen screen = new ConfigScreen(builder.entryBuilder());

		final ConfigCategory general = builder.getOrCreateCategory(Component.translatable("vrcamera.config.general"));
		general.addEntry(screen.toggle("hints", config.hints, defaults.hints, value -> config.hints = value));
		general.addEntry(screen.toggle("indicator", config.indicator, defaults.indicator,
				value -> config.indicator = value));
		general.addEntry(screen.slider("indicatorSize", config.indicatorSize, defaults.indicatorSize, 0.3, 3, 0.1,
				"%.1f", value -> config.indicatorSize = value));
		general.addEntry(screen.slider("throwPower", config.throwPower, defaults.throwPower, 0, 3, 0.1, "%.1f",
				value -> config.throwPower = value));
		general.addEntry(screen.entries.startStrField(Component.translatable("vrcamera.option.chromaColor"),
						config.chromaColor)
				.setDefaultValue(defaults.chromaColor)
				.setTooltipSupplier(help("vrcamera.option.chromaColor.tooltip"))
				.setErrorSupplier(value -> value.trim().matches("#?[0-9a-fA-F]{6}") ? Optional.empty() :
						Optional.of(Component.translatable("vrcamera.option.chromaColor.invalid")))
				.setSaveConsumer(value -> config.chromaColor = value.trim())
				.build());
		general.addEntry(screen.slider("chromaDistance", config.chromaDistance, defaults.chromaDistance, 0, 128, 8,
				"%.0f", value -> config.chromaDistance = value));
		general.addEntry(screen.toggle("debugOverlay", config.debugOverlay, defaults.debugOverlay,
				value -> config.debugOverlay = value));
		general.addEntry(screen.toggle("pauseMode", config.pauseMode, defaults.pauseMode, value -> config.pauseMode = value));
		general.addEntry(screen.toggle("pauseOutput", config.pauseOutput, defaults.pauseOutput, value -> config.pauseOutput = value));
		general.addEntry(screen.toggle("pauseSettings", config.pauseSettings, defaults.pauseSettings, value -> config.pauseSettings = value));
		general.addEntry(screen.toggle("pauseChroma", config.pauseChroma, defaults.pauseChroma, value -> config.pauseChroma = value));
		general.addEntry(screen.toggle("pauseSets", config.pauseSets, defaults.pauseSets, value -> config.pauseSets = value));
		general.addEntry(screen.toggle("pausePalettes", config.pausePalettes, defaults.pausePalettes, value -> config.pausePalettes = value));
		general.addEntry(screen.toggle("pauseMenu", config.pauseMenu, defaults.pauseMenu, value -> config.pauseMenu = value));

		final ConfigCategory desktop = builder.getOrCreateCategory(Component.translatable("vrcamera.config.desktop"));
		desktop.addEntry(screen.selector("screenOutput", ScreenOutput.values(), config.screenOutput,
				defaults.screenOutput, value -> config.screenOutput = value));
		desktop.addEntry(screen.outputSize(config));
		desktop.addEntry(screen.slider("outputFps", config.outputFps, defaults.outputFps, 0, 144, 6, "%.0f",
				value -> config.outputFps = value));
		desktop.addEntry(screen.slider("cameraRenderDistance", config.cameraRenderDistance,
				defaults.cameraRenderDistance, 0, 32, 1, "%.0f", value -> config.cameraRenderDistance = value));
		desktop.addEntry(screen.toggle("cameraHud", config.cameraHud, defaults.cameraHud,
				value -> config.cameraHud = value));
		desktop.addEntry(screen.toggle("cameraTab", config.cameraTab, defaults.cameraTab,
				value -> config.cameraTab = value));
		desktop.addEntry(screen.toggle("mapFullScreen", config.mapFullScreen, defaults.mapFullScreen,
				value -> config.mapFullScreen = value));
		desktop.addEntry(screen.toggle("menusFullScreen", config.menusFullScreen, defaults.menusFullScreen,
				value -> config.menusFullScreen = value));
		desktop.addEntry(screen.selector("jumpSteady", JumpSteady.values(), config.jumpSteady, defaults.jumpSteady,
				value -> config.jumpSteady = value));
		desktop.addEntry(screen.toggle("followTurns", config.followTurns, defaults.followTurns,
				value -> config.followTurns = value));
		desktop.addEntry(screen.slider("holdLag", config.holdLag, defaults.holdLag, 0, 2, 0.05, "%.2f s",
				value -> config.holdLag = value));
		desktop.addEntry(screen.slider("holdShake", config.holdShake, defaults.holdShake, 0, 3, 0.1, "%.1f",
				value -> config.holdShake = value));
		desktop.addEntry(screen.toggle("calmShots", config.calmShots, defaults.calmShots,
				value -> config.calmShots = value));
		desktop.addEntry(screen.toggle("seeThrough", config.seeThrough, defaults.seeThrough,
				value -> config.seeThrough = value));
		desktop.addEntry(screen.slider("seeThroughRadius", config.seeThroughRadius, defaults.seeThroughRadius, 0.5,
				6, 0.25, "%.2f", value -> config.seeThroughRadius = value));
		desktop.addEntry(screen.slider("seeThroughSoftness", config.seeThroughSoftness,
				defaults.seeThroughSoftness, 0, 1, 0.05, "%.2f", value -> config.seeThroughSoftness = value));
		desktop.addEntry(screen.toggle("seeThroughFullCircle", config.seeThroughFullCircle,
				defaults.seeThroughFullCircle, value -> config.seeThroughFullCircle = value));
		desktop.addEntry(screen.slider("menuSize", config.menuSize, defaults.menuSize, 0.5, 3, 0.25, "%.2fx",
				value -> config.menuSize = value));
		desktop.addEntry(screen.entries.startStrField(Component.translatable("vrcamera.option.filmPlayer"),
						config.filmPlayer)
				.setDefaultValue(defaults.filmPlayer)
				.setTooltipSupplier(help("vrcamera.option.filmPlayer.tooltip"))
				.setSaveConsumer(value -> config.filmPlayer = value.trim())
				.build());
		desktop.addEntry(screen.entries.startStrField(Component.translatable("vrcamera.option.filmWith"),
						config.filmWith)
				.setDefaultValue(defaults.filmWith)
				.setTooltipSupplier(help("vrcamera.option.filmWith.tooltip"))
				.setSaveConsumer(value -> config.filmWith = value.trim())
				.build());
		desktop.addEntry(screen.toggle("voiceFromCamera", config.voiceFromCamera, defaults.voiceFromCamera,
				value -> config.voiceFromCamera = value));
		final ConfigCategory vr = builder.getOrCreateCategory(Component.translatable("vrcamera.config.vr"));
		vr.addEntry(screen.toggle("forceMirror", config.forceMirror, defaults.forceMirror,
				value -> config.forceMirror = value));
		vr.addEntry(screen.selector("marker", Marker.values(), config.marker, defaults.marker,
				value -> config.marker = value));
		vr.addEntry(screen.toggle("markerLabel", config.markerLabel, defaults.markerLabel,
				value -> config.markerLabel = value));
		vr.addEntry(screen.slider("markerSize", config.markerSize, defaults.markerSize, 2, 60, 1, "%.0f",
				value -> config.markerSize = value));
		vr.addEntry(screen.toggle("hideHoldingArm", config.hideHoldingArm, defaults.hideHoldingArm,
				value -> config.hideHoldingArm = value));
		vr.addEntry(screen.toggle("attachToSelf", config.attachToSelf, defaults.attachToSelf,
				value -> config.attachToSelf = value));
		vr.addEntry(screen.toggle("selfieScreen", config.selfieScreen, defaults.selfieScreen,
				value -> config.selfieScreen = value));
		vr.addEntry(screen.slider("selfieDistance", config.selfieDistance, defaults.selfieDistance, 0.5, 8,
				0.5, "%.1f", value -> config.selfieDistance = value));
		vr.addEntry(screen.slider("selfieLensAhead", config.selfieLensAhead, defaults.selfieLensAhead, 0, 0.4,
				0.05, "%.2f", value -> config.selfieLensAhead = value));
		vr.addEntry(screen.slider("handStabilize", config.handStabilize, defaults.handStabilize, 0, 1, 0.05,
				"%.2f", value -> config.handStabilize = value));
		vr.addEntry(screen.selector("pullStyle", PullStyle.values(), config.pullStyle, defaults.pullStyle,
				value -> config.pullStyle = value));
		vr.addEntry(screen.slider("pullSeconds", config.pullSeconds, defaults.pullSeconds, 0, 5, 0.25,
				"%.2f s", value -> config.pullSeconds = value));
		vr.addEntry(screen.toggle("pullAllModes", config.pullAllModes, defaults.pullAllModes,
				value -> config.pullAllModes = value));
		vr.addEntry(screen.slider("kickPower", config.kickPower, defaults.kickPower, 0, 3, 0.1,
				"%.1f", value -> config.kickPower = value));
		vr.addEntry(screen.slider("physicsAim", config.physicsAim, defaults.physicsAim, 0, 1, 0.05, "%.2f",
				value -> config.physicsAim = value));
		vr.addEntry(screen.slider("physicsShake", config.physicsShake, defaults.physicsShake, 0, 3, 0.1,
				"%.1f", value -> config.physicsShake = value));
		vr.addEntry(screen.toggle("underwaterLook", config.underwaterLook, defaults.underwaterLook,
				value -> config.underwaterLook = value));
		vr.addEntry(screen.selector("photoGesture", PhotoGesture.values(), config.photoGesture,
				defaults.photoGesture, value -> config.photoGesture = value));
		vr.addEntry(screen.slider("photoHoldSeconds", config.photoHoldSeconds, defaults.photoHoldSeconds, 0, 3,
				0.25, "%.2f s", value -> config.photoHoldSeconds = value));

		final ConfigCategory free = builder.getOrCreateCategory(Component.translatable("vrcamera.config.free"));
		free.addEntry(screen.entries.startTextDescription(
				Component.translatable("vrcamera.config.free.description")).build());
		free.addEntry(screen.toggle("freeAutoSwitch", config.freeAutoSwitch, defaults.freeAutoSwitch,
				value -> config.freeAutoSwitch = value));
		free.addEntry(screen.slider("freeAutoSwitchAngle", config.freeAutoSwitchAngle,
				defaults.freeAutoSwitchAngle, 10, 90, 5, "%.0f", value -> config.freeAutoSwitchAngle = value));
		free.addEntry(screen.slider("freeAutoSwitchSeconds", config.freeAutoSwitchSeconds,
				defaults.freeAutoSwitchSeconds, 0, 1.5, 0.05, "%.2f s", value -> config.freeAutoSwitchSeconds = value));
		free.addEntry(screen.slider("cameraLabelDistance", config.cameraLabelDistance,
				defaults.cameraLabelDistance, 0, 256, 8, "%.0f", value -> config.cameraLabelDistance = value));

		final ConfigCategory photo = builder.getOrCreateCategory(Component.translatable("vrcamera.config.photo"));
		photo.addEntry(screen.toggle("photoSheet", config.photoSheet, defaults.photoSheet,
				value -> config.photoSheet = value));
		photo.addEntry(screen.slider("photoBrightness", config.photoBrightness, defaults.photoBrightness, 0, 1,
				0.05, "%.2f", value -> config.photoBrightness = value));
		photo.addEntry(screen.slider("photoPixels", config.photoPixels, defaults.photoPixels, 0, 1,
				0.05, "%.2f", value -> config.photoPixels = value));
		photo.addEntry(screen.palette(config));
		photo.addEntry(screen.toggle("photoSounds", config.photoSounds, defaults.photoSounds,
				value -> config.photoSounds = value));
		photo.addEntry(screen.toggle("photoPreview", config.photoPreview, defaults.photoPreview,
				value -> config.photoPreview = value));
		photo.addEntry(screen.slider("photoPreviewSeconds", config.photoPreviewSeconds, defaults.photoPreviewSeconds,
				0, 3, 0.1, "%.1f s", value -> config.photoPreviewSeconds = value));
		photo.addEntry(screen.slider("photoPreviewDistance", config.photoPreviewDistance,
				defaults.photoPreviewDistance, 1, 8, 0.5, "%.1f", value -> config.photoPreviewDistance = value));
		photo.addEntry(screen.toggle("photoClipboard", config.photoClipboard, defaults.photoClipboard,
				value -> config.photoClipboard = value));

		final ConfigCategory server = builder.getOrCreateCategory(Component.translatable("vrcamera.config.server"));
		server.addEntry(screen.toggle("photoReplaceOldest", config.photoReplaceOldest, defaults.photoReplaceOldest,
				value -> config.photoReplaceOldest = value));
		server.addEntry(screen.toggle("showOthersPhotos", config.showOthersPhotos, defaults.showOthersPhotos,
				value -> config.showOthersPhotos = value));
		server.addEntry(screen.toggle("showCustomPhotos", config.showCustomPhotos, defaults.showCustomPhotos,
				value -> config.showCustomPhotos = value));
		server.addEntry(screen.toggle("shareCamera", config.shareCamera, defaults.shareCamera,
				value -> config.shareCamera = value));
		server.addEntry(screen.toggle("serverCameras", config.serverCameras, defaults.serverCameras,
				value -> config.serverCameras = value));
		server.addEntry(screen.slider("othersCameras", config.othersCameras, defaults.othersCameras, 0, 16, 1,
				"%.0f", value -> config.othersCameras = value));

		final ConfigCategory motion = builder.getOrCreateCategory(Component.translatable("vrcamera.config.motion"));
		motion.addEntry(screen.slider("aimHeight", config.aimHeight, defaults.aimHeight, 0, 1, 0.05, "%.2f",
				value -> config.aimHeight = value));
		motion.addEntry(screen.slider("faceDistance", config.faceDistance, defaults.faceDistance, 0, 4, 0.25,
				"%.2f", value -> config.faceDistance = value));
		motion.addEntry(screen.slider("positionLag", config.positionLag, defaults.positionLag, 0, 2, 0.05, "%.2f s",
				value -> config.positionLag = value));
		motion.addEntry(screen.slider("lookLag", config.lookLag, defaults.lookLag, 0, 1, 0.01, "%.2f s",
				value -> config.lookLag = value));
		motion.addEntry(screen.slider("turnLag", config.turnLag, defaults.turnLag, 0.1, 4, 0.1, "%.1f s",
				value -> config.turnLag = value));
		motion.addEntry(screen.slider("turnDeadzone", config.turnDeadzone, defaults.turnDeadzone, 0, 90, 1, "%.0f°",
				value -> config.turnDeadzone = value));
		motion.addEntry(screen.slider("leadRoom", config.leadRoom, defaults.leadRoom, 0, 1, 0.05, "%.2f s",
				value -> config.leadRoom = value));
		motion.addEntry(screen.slider("leadRoomMax", config.leadRoomMax, defaults.leadRoomMax, 0, 3, 0.1, "%.1f",
				value -> config.leadRoomMax = value));
		motion.addEntry(screen.toggle("keepCentered", config.keepCentered, defaults.keepCentered,
				value -> config.keepCentered = value));
		motion.addEntry(screen.toggle("groupShots", config.groupShots, defaults.groupShots,
				value -> config.groupShots = value));
		motion.addEntry(screen.slider("groupShotsReach", config.groupShotsReach, defaults.groupShotsReach, 2, 16,
				0.5, "%.1f", value -> config.groupShotsReach = value));
		motion.addEntry(screen.slider("orbitSpeed", config.orbitSpeed, defaults.orbitSpeed, 0, 60, 1, "%.0f°/s",
				value -> config.orbitSpeed = value));
		motion.addEntry(screen.slider("droneSpeed", config.droneSpeed, defaults.droneSpeed, -30, 30, 1, "%.0f",
				value -> config.droneSpeed = value));
		motion.addEntry(screen.toggle("speedFov", config.speedFov, defaults.speedFov,
				value -> config.speedFov = value));

		final ConfigCategory collision = builder.getOrCreateCategory(
				Component.translatable("vrcamera.config.collision"));
		collision.addEntry(screen.slider("collisionRadius", config.collisionRadius, defaults.collisionRadius,
				0.05, 0.5, 0.01, "%.2f", value -> config.collisionRadius = value));
		collision.addEntry(screen.slider("collisionMargin", config.collisionMargin, defaults.collisionMargin,
				0, 0.5, 0.01, "%.2f", value -> config.collisionMargin = value));
		collision.addEntry(screen.slider("softOcclusionTime", config.softOcclusionTime, defaults.softOcclusionTime,
				0, 2, 0.05, "%.2f s", value -> config.softOcclusionTime = value));
		collision.addEntry(screen.slider("occlusionRatio", config.occlusionRatio, defaults.occlusionRatio,
				0.1, 0.9, 0.05, "%.2f", value -> config.occlusionRatio = value));
		collision.addEntry(screen.slider("occlusionCutTime", config.occlusionCutTime, defaults.occlusionCutTime,
				0.1, 5, 0.1, "%.1f s", value -> config.occlusionCutTime = value));

		final ConfigCategory director = builder.getOrCreateCategory(Component.translatable("vrcamera.config.director"));
		director.addEntry(screen.toggle("directorManual", config.directorManual, defaults.directorManual,
				value -> config.directorManual = value));
		director.addEntry(screen.selector("aimView", AimView.values(), config.aimView, defaults.aimView,
				value -> config.aimView = value));
		director.addEntry(screen.selector("pace", Pace.values(), config.pace, defaults.pace,
				value -> config.pace = value));
		director.addEntry(screen.selector("transition", Transition.values(), config.transition, defaults.transition,
				value -> config.transition = value));
		director.addEntry(screen.slider("blendChance", config.blendChance, defaults.blendChance, 0, 1, 0.05, "%.2f",
				value -> config.blendChance = value));
		director.addEntry(screen.slider("minShotTime", config.minShotTime, defaults.minShotTime, 0, 15, 0.5,
				"%.1f s", value -> config.minShotTime = value));
		director.addEntry(screen.slider("manualHoldSeconds", config.manualHoldSeconds, defaults.manualHoldSeconds,
				0, 120, 1, "%.0f s", value -> config.manualHoldSeconds = value));
		director.addEntry(screen.toggle("events", config.events, defaults.events, value -> config.events = value));
		director.addEntry(screen.toggle("menuShotChat", config.menuShotChat, defaults.menuShotChat,
				value -> config.menuShotChat = value));
		director.addEntry(screen.toggle("customInRotation", config.customInRotation, defaults.customInRotation,
				value -> config.customInRotation = value));
		director.addEntry(screen.toggle("povHome", config.povHome, defaults.povHome, value -> config.povHome = value));
		director.addEntry(screen.slider("povHomeSeconds", config.povHomeSeconds, defaults.povHomeSeconds, 10, 300, 5,
				"%.0f s", value -> config.povHomeSeconds = value));

		final ConfigCategory shots = builder.getOrCreateCategory(Component.translatable("vrcamera.config.shots"));
		for (final ShotType type : ShotType.values()) {
			if (type == ShotType.CUSTOM) {
				continue;
			}
			final ShotConfig shot = config.shot(type);
			final String name = type.name().toLowerCase(Locale.ROOT);
			final SubCategoryBuilder group = screen.entries
					.startSubCategory(Component.translatable("vrcamera.shot." + name))
					.setTooltip(Component.translatable("vrcamera.shot." + name + ".tooltip"));
			screen.addShot(group, shot, type.defaults(), true, type.turnsToAim());
			shots.addEntry(group.build());
		}

		final ConfigCategory presets = builder.getOrCreateCategory(Component.translatable("vrcamera.config.presets"));
		presets.addEntry(screen.entries.startTextDescription(
				Component.translatable("vrcamera.config.presets.description")).build());
		final ShotConfig presetDefaults = CameraConfig.defaultPreset();
		for (int i = 0; i < config.presets.size(); i++) {
			final SubCategoryBuilder group = screen.entries.startSubCategory(
							Component.translatable("vrcamera.config.preset", i + 1))
					.setExpanded(i == config.activePreset);
			screen.addShot(group, config.presets.get(i), presetDefaults, false, true);
			presets.addEntry(group.build());
		}

		return builder.build();
	}

	/**
	 * What an option does, shown next to the mouse. Only while Shift is held: these are whole sentences, and over
	 * a slider they would cover the value that is being set
	 */
	private static Supplier<Optional<Component[]>> help(String key) {
		return () -> Optional.of(new Component[]{Component.translatable(
				Minecraft.getInstance().hasShiftDown() ? key : "vrcamera.config.help")});
	}

	private static int toStep(double value, double min, double step, int steps) {
		return Math.clamp(Math.round((value - min) / step), 0, steps);
	}

	/**
	 * @param regular if this is a shot of the director, and not one placed by hand
	 */
	private void addShot(
			SubCategoryBuilder group, ShotConfig shot, ShotConfig defaults, boolean regular, boolean aims) {
		group.add(shotToggle("enabled", shot.enabled, defaults.enabled, value -> shot.enabled = value));
		group.add(shotSlider("weight", shot.weight, defaults.weight, 0, 3, 0.1, "%.1f",
				value -> shot.weight = value));

		group.add(shotSlider("azimuth", shot.azimuth, defaults.azimuth, regular ? 0 : -180, 180, 1, "%.0f°",
				value -> shot.azimuth = value));
		group.add(shotSlider("elevation", shot.elevation, defaults.elevation, -80, 85, 1, "%.0f°",
				value -> shot.elevation = value));
		group.add(shotSlider("distance", shot.distance, defaults.distance, 0.5, 20, 0.1, "%.1f",
				value -> shot.distance = value));
		group.add(shotSlider("fov", shot.fov, defaults.fov, 20, 110, 1, "%.0f°", value -> shot.fov = value));
		group.add(shotSlider("minDuration", shot.minDuration, defaults.minDuration, 1, 120, 0.5, "%.1f s",
				value -> shot.minDuration = value));
		group.add(shotSlider("maxDuration", shot.maxDuration, defaults.maxDuration, 1, 180, 0.5, "%.1f s",
				value -> shot.maxDuration = value));
		group.add(shotToggle("aimTurn", shot.aimTurn != null ? shot.aimTurn : aims, aims,
				value -> shot.aimTurn = value));
	}

	private AbstractConfigListEntry<?> toggle(String field, boolean value, boolean def, Consumer<Boolean> save) {
		return toggleEntry("vrcamera.option." + field, value, def, save);
	}

	private AbstractConfigListEntry<?> shotToggle(String field, boolean value, boolean def, Consumer<Boolean> save) {
		return toggleEntry("vrcamera.shot.field." + field, value, def, save);
	}

	private AbstractConfigListEntry<?> toggleEntry(String key, boolean value, boolean def, Consumer<Boolean> save) {
		return entries.startBooleanToggle(Component.translatable(key), value)
				.setDefaultValue(def)
				.setTooltipSupplier(help(key + ".tooltip"))
				.setSaveConsumer(save)
				.build();
	}

	private <T extends Enum<T>> AbstractConfigListEntry<?> selector(
			String field, T[] values, T value, T def, Consumer<T> save) {
		final String key = "vrcamera.option." + field;
		return entries.startSelector(Component.translatable(key), values, value)
				.setDefaultValue(def)
				.setNameProvider(option -> Component.translatable(key + "." + option.name().toLowerCase(Locale.ROOT)))
				.setTooltipSupplier(help(key + ".tooltip"))
				.setSaveConsumer(save)
				.build();
	}

	private AbstractConfigListEntry<?> palette(CameraConfig config) {
		final String key = "vrcamera.option.photoPalette";
		final List<String> names = new ArrayList<>();
		names.add(Palettes.MAP_COLORS);
		names.addAll(Palettes.names());
		final String current = Palettes.selected();
		if (!names.contains(current)) {
			names.add(current);
		}
		return entries.startSelector(Component.translatable(key), names.toArray(new String[0]), current)
				.setDefaultValue(Palettes.BUILT_IN)
				.setNameProvider(name -> name.isEmpty() ? Component.translatable(key + ".map") :
						Component.literal(name))
				.setTooltipSupplier(help(key + ".tooltip"))
				.setSaveConsumer(name -> config.photoPalette = name)
				.build();
	}

	private AbstractConfigListEntry<?> outputSize(CameraConfig config) {
		final String key = "vrcamera.option.outputSize";
		final List<int[]> sizes = new ArrayList<>();
		sizes.add(new int[]{0, 0});
		sizes.addAll(Arrays.asList(OUTPUT_SIZES));
		final int width = config.hasOutputSize() ? config.outputWidth : 0;
		final int height = config.hasOutputSize() ? config.outputHeight : 0;
		int[] current = sizes.stream().filter(size -> size[0] == width && size[1] == height).findFirst().orElse(null);
		if (current == null) {
			current = new int[]{width, height};
			sizes.add(current);
		}
		return entries.startSelector(Component.translatable(key), sizes.toArray(new int[0][]), current)
				.setDefaultValue(sizes.getFirst())
				.setNameProvider(size -> size[0] > 0 ? Component.literal(size[0] + "×" + size[1]) :
						Component.translatable(key + ".auto"))
				.setTooltipSupplier(help(key + ".tooltip"))
				.setSaveConsumer(size -> {
					final boolean changed = size[0] != width || size[1] != height;
					config.outputWidth = size[0];
					config.outputHeight = size[1];

					if (changed && size[0] > 0) {
						OutputWindow.setSize(size[0], size[1]);
					}
				})
				.build();
	}

	private AbstractConfigListEntry<?> slider(
			String field, double value, double def, double min, double max, double step, String format,
			Consumer<Double> save) {
		return sliderEntry("vrcamera.option." + field, value, def, min, max, step, format, save);
	}

	private AbstractConfigListEntry<?> shotSlider(
			String field, double value, double def, double min, double max, double step, String format,
			Consumer<Double> save) {
		return sliderEntry("vrcamera.shot.field." + field, value, def, min, max, step, format, save);
	}

	/**
	 * Cloth Config only has sliders for whole numbers, so the slider counts steps, and shows the value those stand for.
	 * A slider instead of a number field, because typing numbers in VR is no fun.
	 */
	private AbstractConfigListEntry<?> sliderEntry(
			String key, double value, double def, double min, double max, double step, String format,
			Consumer<Double> save) {
		final int steps = (int) Math.round((max - min) / step);
		return entries.startIntSlider(Component.translatable(key), toStep(value, min, step, steps), 0, steps)
				.setDefaultValue(toStep(def, min, step, steps))
				.setTextGetter(index -> Component.literal(String.format(Locale.ROOT, format, min + index * step)))
				.setTooltipSupplier(help(key + ".tooltip"))
				.setSaveConsumer(index -> save.accept(min + index * step))
				.build();
	}
}
