package ru.deelter.vrcamera.client.gui;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import ru.deelter.vrcamera.client.desktop.CameraTuning;
import ru.deelter.vrcamera.client.desktop.DesktopCamera;
import ru.deelter.vrcamera.client.shot.ShotType;

import java.util.Locale;

/**
 * What one free camera does its own way, opened by a short click with the use key while sneaking at it. The same
 * as /cam tune does: an empty field is as the settings say. The button to film keeps it and films with the camera
 * from the start right away, done and Escape only keep it
 */
public class CameraTuneScreen extends Screen {
	private static final int WIDTH = 260;
	private static final int BUTTON_HEIGHT = 20;
	private static final int GAP = 4;
	private static final int LABEL = 92;
	private static final int SHAKE_STEPS = 20;

	private final String name;
	private final DesktopCamera camera = DesktopCamera.INSTANCE;
	private EditBox label;
	private EditBox fov;
	private EditBox zoomTo;
	private EditBox zoomSeconds;
	private double shake;
	private EditBox roll;
	private Boolean gaze;
	private Boolean chroma;
	private ShotType shot;
	private StringWidget status;
	private boolean deleting;
	private boolean fixed;
	private String loop;

	public CameraTuneScreen(String name) {
		super(Component.translatable("vrcamera.gui.tune", name));
		this.name = name;
	}

	@Override
	protected void init() {
		final CameraTuning tuning = camera.tuning(name);
		if (tuning == null) {
			leave();
			return;
		}
		final int x = width / 2 - WIDTH / 2;
		final int field = WIDTH - LABEL;
		final int third = (field - GAP * 2) / 3;
		final int half = (WIDTH - GAP) / 2;
		int y = Math.max(8, height / 2 - 144);
		addRenderableWidget(new StringWidget(x, y, WIDTH, BUTTON_HEIGHT, title, font));
		y += BUTTON_HEIGHT + GAP;
		label("vrcamera.gui.tune.name", x, y);
		this.label = addRenderableWidget(new EditBox(font, x + LABEL, y, field, BUTTON_HEIGHT,
				Component.translatable("vrcamera.gui.tune.name")));
		this.label.setMaxLength(24);
		this.label.setHint(Component.translatable("vrcamera.gui.tune.name.hint").withStyle(ChatFormatting.DARK_GRAY));
		this.label.setValue(camera.cameraRows().stream().filter(row -> row.name().equals(name)).findFirst()
				.map(DesktopCamera.CameraRow::label).orElse(""));
		y += BUTTON_HEIGHT + GAP;

		label("vrcamera.gui.tune.zoom", x, y);
		fov = number(x + LABEL, y, third, camera.cameraFov(name), "vrcamera.gui.tune.from");
		zoomTo = number(x + LABEL + third + GAP, y, third, tuning.zoomTo, "vrcamera.gui.tune.to");
		zoomSeconds = number(x + LABEL + (third + GAP) * 2, y, third, tuning.zoomSeconds, "vrcamera.gui.tune.seconds");
		y += BUTTON_HEIGHT + GAP;
		loop = tuning.zoomLoop;
		addRenderableWidget(Button.builder(loopLabel(), button -> {
			loop = loop == null ? CameraTuning.LOOP_SMOOTH : CameraTuning.LOOP_SMOOTH.equals(loop) ?
					CameraTuning.LOOP_SNAP : null;
			button.setMessage(loopLabel());
		}).tooltip(Tooltip.create(Component.translatable("vrcamera.gui.tune.loop.tooltip")))
				.bounds(x + LABEL, y, field, BUTTON_HEIGHT).build());
		y += BUTTON_HEIGHT + GAP;
		label("vrcamera.gui.tune.shake", x, y);
		shake = tuning.shake == null ? 0 : tuning.shake;
		addRenderableWidget(new AbstractSliderButton(x + LABEL, y, field, BUTTON_HEIGHT, shakeLabel(), shake) {
			@Override
			protected void updateMessage() {
				setMessage(shakeLabel());
			}

			@Override
			protected void applyValue() {
				shake = Math.round(value * SHAKE_STEPS) / (double) SHAKE_STEPS;
			}
		});
		y += BUTTON_HEIGHT + GAP;
		label("vrcamera.gui.tune.roll", x, y);
		roll = number(x + LABEL, y, field, tuning.roll, "vrcamera.gui.tune.roll.hint");
		y += BUTTON_HEIGHT + GAP;
		shot = tuning.shotType();
		addRenderableWidget(Button.builder(shotLabel(), button -> {
			shot = nextShot(shot);
			button.setMessage(shotLabel());
		}).tooltip(Tooltip.create(Component.translatable("vrcamera.gui.tune.shot.tooltip")))
				.bounds(x, y, WIDTH, BUTTON_HEIGHT).build());
		y += BUTTON_HEIGHT + GAP;

		gaze = tuning.gaze;
		chroma = tuning.chroma;
		addRenderableWidget(Button.builder(choiceLabel("gaze", gaze), button -> {
			gaze = next(gaze);
			button.setMessage(choiceLabel("gaze", gaze));
		}).tooltip(Tooltip.create(Component.translatable("vrcamera.gui.tune.gaze.tooltip")))
				.bounds(x, y, half, BUTTON_HEIGHT).build());
		addRenderableWidget(Button.builder(choiceLabel("chroma", chroma), button -> {
			chroma = next(chroma);
			button.setMessage(choiceLabel("chroma", chroma));
		}).tooltip(Tooltip.create(Component.translatable("vrcamera.gui.tune.chroma.tooltip")))
				.bounds(x + half + GAP, y, half, BUTTON_HEIGHT).build());
		y += BUTTON_HEIGHT + GAP * 3;

		addRenderableWidget(Button.builder(Component.translatable("vrcamera.gui.tune.film"), button -> {
			if (apply(true)) {
				status(fixed ? Component.translatable("vrcamera.gui.tune.bad").withStyle(ChatFormatting.RED) :
						Component.translatable("vrcamera.gui.tune.filmed"));
			}
		}).tooltip(Tooltip.create(Component.translatable("vrcamera.gui.tune.film.tooltip")))
				.bounds(x, y, half, BUTTON_HEIGHT).build());
		addRenderableWidget(Button.builder(Component.translatable("vrcamera.gui.tune.fly"), button -> {
			if (apply(false)) {
				camera.flyToCamera(name);
				leave();
			}
		}).tooltip(Tooltip.create(Component.translatable("vrcamera.gui.tune.fly.tooltip")))
				.bounds(x + half + GAP, y, half, BUTTON_HEIGHT).build());
		y += BUTTON_HEIGHT + GAP;
		addRenderableWidget(Button.builder(Component.translatable("vrcamera.gui.tune.reset"), button -> {
			zoomTo.setValue("");
			zoomSeconds.setValue("");
			loop = null;
			shake = 0;
			roll.setValue("");
			gaze = null;
			chroma = null;
			shot = null;
			if (apply(false)) {
				rebuildWidgets();
			}
		}).bounds(x, y, half, BUTTON_HEIGHT).build());
		addRenderableWidget(Button.builder(Component.translatable("vrcamera.gui.tune.delete"), button -> {
			if (!deleting) {
				deleting = true;
				button.setMessage(Component.translatable("vrcamera.gui.sets.delete.confirm"));
				return;
			}
			camera.removeCamera(name);
			leave();
		}).bounds(x + half + GAP, y, half, BUTTON_HEIGHT).build());
		y += BUTTON_HEIGHT + GAP;
		status = addRenderableWidget(new StringWidget(x, y, WIDTH, BUTTON_HEIGHT, Component.empty(), font));
		y += BUTTON_HEIGHT + GAP;
		addRenderableWidget(Button.builder(Component.translatable("gui.done"), button -> onClose()).bounds(x, Math.min(height - BUTTON_HEIGHT - GAP, y), WIDTH, BUTTON_HEIGHT).build());
	}

	/**
	 * Escape keeps what was typed too. What is out of range is put back into it, and said over the hotbar
	 */
	@Override
	public void onClose() {
		if (camera.tuning(name) != null && apply(false) && fixed && minecraft.player != null) {
			final Component said = Component.translatable("vrcamera.gui.tune.bad");
			minecraft.player.displayClientMessage(said, true);
		}
		leave();
	}

	private void leave() {
		minecraft.setScreen(null);
	}

	@Override
	public boolean isPauseScreen() {
		return false;
	}

	private void label(String key, int x, int y) {
		addRenderableWidget(new StringWidget(x, y, LABEL - GAP, BUTTON_HEIGHT, Component.translatable(key), font));
	}

	private EditBox number(int x, int y, int width, Double value, String hint) {
		final EditBox box = addRenderableWidget(new EditBox(font, x, y, width, BUTTON_HEIGHT,
				Component.translatable(hint)));
		box.setMaxLength(8);
		box.setHint(Component.translatable(hint).withStyle(ChatFormatting.DARK_GRAY));
		box.setValue(value == null ? "" : round(value));
		return box;
	}

	private static String round(double value) {
		return value == Math.rint(value) ? String.valueOf((long) value) : String.valueOf(value);
	}

	/**
	 * keeps what was typed
	 *
	 * @param film to film with the camera from the start as well
	 * @return false if the camera is gone. What is out of range is put back into it first, what is not a number is
	 * cleared, {@link #fixed} says if any was
	 */
	private boolean apply(boolean film) {
		fixed = false;
		final Double from = read(fov, CameraTuning.LEAST_FOV, CameraTuning.MOST_FOV);
		final Double to = read(zoomTo, CameraTuning.LEAST_FOV, CameraTuning.MOST_FOV);
		final Double seconds = read(zoomSeconds, 0, CameraTuning.LONGEST_ZOOM);
		final Double tilt = read(roll, -180, 180);
		final CameraTuning tuning = camera.tuning(name);
		if (tuning == null) {
			return false;
		}
		tuning.zoomTo = to;
		tuning.zoomSeconds = seconds;
		tuning.zoomLoop = loop;
		tuning.shake = shake == 0 ? null : shake;
		tuning.roll = tilt == null || tilt == 0 ? null : tilt;
		tuning.gaze = gaze;
		tuning.chroma = chroma;
		tuning.setShot(shot);
		camera.renameCamera(name, label.getValue());
		camera.retuned(name, from, film);
		return true;
	}

	/**
	 * @return the number typed, put back into its range and shown so. Null for nothing, or what is not a number
	 */
	private Double read(EditBox box, double least, double most) {
		final String typed = box.getValue().trim().replace(',', '.');
		if (typed.isEmpty()) {
			return null;
		}
		double value;
		try {
			value = Double.parseDouble(typed);
		} catch (NumberFormatException e) {
			value = Double.NaN;
		}
		if (!Double.isFinite(value)) {
			fixed = true;
			box.setValue("");
			return null;
		}
		if (value < least || value > most) {
			fixed = true;
			value = Math.clamp(value, least, most);
			box.setValue(round(value));
		}
		return value;
	}

	private void status(Component said) {
		deleting = false;
		status.setMessage(said);
	}

	private static Boolean next(Boolean value) {
		return value == null ? Boolean.TRUE : value ? Boolean.FALSE : null;
	}

	private Component loopLabel() {
		return Component.translatable("vrcamera.gui.tune.loop", Component.translatable(
				"vrcamera.gui.tune.loop." + (loop == null ? "once" : loop)));
	}

	private Component shakeLabel() {
		return shake == 0 ? Component.translatable("options.off") :
				Component.literal(Math.round(shake * 100) + "%");
	}

	private static ShotType nextShot(ShotType type) {
		final int at = type == null ? 0 : CameraTuning.SHOTS.indexOf(type) + 1;
		return at < CameraTuning.SHOTS.size() ? CameraTuning.SHOTS.get(at) : null;
	}

	private Component shotLabel() {
		return Component.translatable("vrcamera.gui.tune.shot", shot == null ?
				Component.translatable("vrcamera.gui.tune.shot.none") :
				Component.translatable("vrcamera.shot." + shot.name().toLowerCase(Locale.ROOT)));
	}

	private static Component choiceLabel(String what, Boolean value) {
		return Component.translatable("vrcamera.gui.tune." + what, Component.translatable(
				value == null ? "vrcamera.gui.tune.asSet" : value ? "options.on" : "options.off"));
	}
}
