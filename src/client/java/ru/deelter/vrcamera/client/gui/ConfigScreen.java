package ru.deelter.vrcamera.client.gui;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import ru.deelter.vrcamera.client.config.*;
import ru.deelter.vrcamera.client.desktop.OutputWindow;
import ru.deelter.vrcamera.client.photo.Palettes;
import ru.deelter.vrcamera.client.shot.ShotType;

import java.util.*;

/**
 * what is in the settings: the pages, and what each option changes
 */
public final class ConfigScreen {
	private static final int[][] OUTPUT_SIZES = {
			{1280, 720}, {1920, 1080}, {2560, 1440}, {3840, 2160}, {1080, 1920}, {1440, 2560}};
	private static final String OPTION = "vrcamera.option.";
	private static final String SHOT_FIELD = "vrcamera.shot.field.";

	private ConfigScreen() {
	}

	public static Screen create(Screen parent) {
		final CameraConfig config = CameraConfig.current();
		final CameraConfig defaults = new CameraConfig();
		final Pace pace = config.pace;

		final ConfigPage root = new ConfigPage(Component.translatable("vrcamera.config.title"), null, OPTION);

		final ConfigPage general = root.page(Component.translatable("vrcamera.config.general"), null, OPTION);
		general.toggle("hints", config.hints, defaults.hints, value -> config.hints = value);
		general.toggle("indicator", config.indicator, defaults.indicator,
				value -> config.indicator = value);
		general.slider("indicatorSize", config.indicatorSize, defaults.indicatorSize, 0.3, 3, 0.1,
				"%.1f", value -> config.indicatorSize = value);
		general.slider("throwPower", config.throwPower, defaults.throwPower, 0, 3, 0.1, "%.1f",
				value -> config.throwPower = value);
		general.text("chromaColor", config.chromaColor, defaults.chromaColor,
				value -> value.matches("#?[0-9a-fA-F]{6}"), value -> config.chromaColor = value);
		general.slider("chromaDistance", config.chromaDistance, defaults.chromaDistance, 0, 128, 8,
				"%.0f", value -> config.chromaDistance = value);
		general.toggle("debugOverlay", config.debugOverlay, defaults.debugOverlay,
				value -> config.debugOverlay = value);
		general.toggle("pauseMode", config.pauseMode, defaults.pauseMode, value -> config.pauseMode = value);
		general.toggle("pauseOutput", config.pauseOutput, defaults.pauseOutput, value -> config.pauseOutput = value);
		general.toggle("pauseSettings", config.pauseSettings, defaults.pauseSettings, value -> config.pauseSettings = value);
		general.toggle("pauseChroma", config.pauseChroma, defaults.pauseChroma, value -> config.pauseChroma = value);
		general.toggle("pauseSets", config.pauseSets, defaults.pauseSets, value -> config.pauseSets = value);
		general.toggle("pausePalettes", config.pausePalettes, defaults.pausePalettes, value -> config.pausePalettes = value);
		general.toggle("pauseMenu", config.pauseMenu, defaults.pauseMenu, value -> config.pauseMenu = value);

		final ConfigPage desktop = root.page(Component.translatable("vrcamera.config.desktop"), null, OPTION);
		desktop.selector("screenOutput", ScreenOutput.values(), config.screenOutput,
				defaults.screenOutput, value -> config.screenOutput = value);
		addOutputSize(desktop, config);
		desktop.slider("outputFps", config.outputFps, defaults.outputFps, 0, 144, 6, "%.0f",
				value -> config.outputFps = value);
		desktop.slider("cameraRenderDistance", config.cameraRenderDistance,
				defaults.cameraRenderDistance, 0, 32, 1, "%.0f", value -> config.cameraRenderDistance = value);
		desktop.toggle("cameraHud", config.cameraHud, defaults.cameraHud,
				value -> config.cameraHud = value);
		desktop.toggle("cameraTab", config.cameraTab, defaults.cameraTab,
				value -> config.cameraTab = value);
		desktop.toggle("mapFullScreen", config.mapFullScreen, defaults.mapFullScreen,
				value -> config.mapFullScreen = value);
		desktop.toggle("menusFullScreen", config.menusFullScreen, defaults.menusFullScreen,
				value -> config.menusFullScreen = value);
		desktop.selector("jumpSteady", JumpSteady.values(), config.jumpSteady, defaults.jumpSteady,
				value -> config.jumpSteady = value);
		desktop.toggle("followTurns", config.followTurns, defaults.followTurns,
				value -> config.followTurns = value);
		desktop.slider("holdLag", config.holdLag, defaults.holdLag, 0, 2, 0.05, "%.2f s",
				value -> config.holdLag = value);
		desktop.slider("holdShake", config.holdShake, defaults.holdShake, 0, 3, 0.1, "%.1f",
				value -> config.holdShake = value);
		desktop.toggle("calmShots", config.calmShots, defaults.calmShots,
				value -> config.calmShots = value);
		desktop.toggle("seeThrough", config.seeThrough, defaults.seeThrough,
				value -> config.seeThrough = value);
		desktop.slider("seeThroughRadius", config.seeThroughRadius, defaults.seeThroughRadius, 0.5,
				6, 0.25, "%.2f", value -> config.seeThroughRadius = value);
		desktop.slider("seeThroughSoftness", config.seeThroughSoftness,
				defaults.seeThroughSoftness, 0, 1, 0.05, "%.2f", value -> config.seeThroughSoftness = value);
		desktop.toggle("seeThroughFullCircle", config.seeThroughFullCircle,
				defaults.seeThroughFullCircle, value -> config.seeThroughFullCircle = value);
		desktop.slider("menuSize", config.menuSize, defaults.menuSize, 0.5, 3, 0.25, "%.2fx",
				value -> config.menuSize = value);
		desktop.text("filmPlayer", config.filmPlayer, defaults.filmPlayer, value -> true,
				value -> config.filmPlayer = value);
		desktop.text("filmWith", config.filmWith, defaults.filmWith, value -> true,
				value -> config.filmWith = value);
		desktop.toggle("voiceFromCamera", config.voiceFromCamera, defaults.voiceFromCamera,
				value -> config.voiceFromCamera = value);
		final ConfigPage vr = root.page(Component.translatable("vrcamera.config.vr"), null, OPTION);
		vr.toggle("forceMirror", config.forceMirror, defaults.forceMirror,
				value -> config.forceMirror = value);
		vr.selector("marker", Marker.values(), config.marker, defaults.marker,
				value -> config.marker = value);
		vr.toggle("markerLabel", config.markerLabel, defaults.markerLabel,
				value -> config.markerLabel = value);
		vr.slider("markerSize", config.markerSize, defaults.markerSize, 2, 60, 1, "%.0f",
				value -> config.markerSize = value);
		vr.toggle("hideHoldingArm", config.hideHoldingArm, defaults.hideHoldingArm,
				value -> config.hideHoldingArm = value);
		vr.toggle("attachToSelf", config.attachToSelf, defaults.attachToSelf,
				value -> config.attachToSelf = value);
		vr.toggle("selfieScreen", config.selfieScreen, defaults.selfieScreen,
				value -> config.selfieScreen = value);
		vr.slider("selfieDistance", config.selfieDistance, defaults.selfieDistance, 0.5, 8,
				0.5, "%.1f", value -> config.selfieDistance = value);
		vr.slider("selfieLensAhead", config.selfieLensAhead, defaults.selfieLensAhead, 0, 0.4,
				0.05, "%.2f", value -> config.selfieLensAhead = value);
		vr.slider("handStabilize", config.handStabilize, defaults.handStabilize, 0, 1, 0.05,
				"%.2f", value -> config.handStabilize = value);
		vr.selector("pullStyle", PullStyle.values(), config.pullStyle, defaults.pullStyle,
				value -> config.pullStyle = value);
		vr.slider("pullSeconds", config.pullSeconds, defaults.pullSeconds, 0, 5, 0.25,
				"%.2f s", value -> config.pullSeconds = value);
		vr.toggle("pullAllModes", config.pullAllModes, defaults.pullAllModes,
				value -> config.pullAllModes = value);
		vr.slider("kickPower", config.kickPower, defaults.kickPower, 0, 3, 0.1,
				"%.1f", value -> config.kickPower = value);
		vr.slider("physicsAim", config.physicsAim, defaults.physicsAim, 0, 1, 0.05, "%.2f",
				value -> config.physicsAim = value);
		vr.slider("physicsShake", config.physicsShake, defaults.physicsShake, 0, 3, 0.1,
				"%.1f", value -> config.physicsShake = value);
		vr.toggle("underwaterLook", config.underwaterLook, defaults.underwaterLook,
				value -> config.underwaterLook = value);
		vr.selector("photoGesture", PhotoGesture.values(), config.photoGesture,
				defaults.photoGesture, value -> config.photoGesture = value);
		vr.slider("photoHoldSeconds", config.photoHoldSeconds, defaults.photoHoldSeconds, 0, 3,
				0.25, "%.2f s", value -> config.photoHoldSeconds = value);

		final ConfigPage free = root.page(Component.translatable("vrcamera.config.free"), null, OPTION);
		free.description = Component.translatable("vrcamera.config.free.description");
		free.toggle("freeAutoSwitch", config.freeAutoSwitch, defaults.freeAutoSwitch,
				value -> config.freeAutoSwitch = value);
		free.slider("freeAutoSwitchAngle", config.freeAutoSwitchAngle,
				defaults.freeAutoSwitchAngle, 10, 90, 5, "%.0f", value -> config.freeAutoSwitchAngle = value);
		free.slider("freeAutoSwitchSeconds", config.freeAutoSwitchSeconds,
				defaults.freeAutoSwitchSeconds, 0, 1.5, 0.05, "%.2f s", value -> config.freeAutoSwitchSeconds = value);
		free.slider("cameraLabelDistance", config.cameraLabelDistance,
				defaults.cameraLabelDistance, 0, 256, 8, "%.0f", value -> config.cameraLabelDistance = value);

		final ConfigPage photo = root.page(Component.translatable("vrcamera.config.photo"), null, OPTION);
		photo.toggle("photoSheet", config.photoSheet, defaults.photoSheet,
				value -> config.photoSheet = value);
		photo.slider("photoBrightness", config.photoBrightness, defaults.photoBrightness, 0, 1,
				0.05, "%.2f", value -> config.photoBrightness = value);
		photo.slider("photoPixels", config.photoPixels, defaults.photoPixels, 0, 1,
				0.05, "%.2f", value -> config.photoPixels = value);
		addPalette(photo, config);
		photo.toggle("photoSounds", config.photoSounds, defaults.photoSounds,
				value -> config.photoSounds = value);
		photo.toggle("photoPreview", config.photoPreview, defaults.photoPreview,
				value -> config.photoPreview = value);
		photo.slider("photoPreviewSeconds", config.photoPreviewSeconds, defaults.photoPreviewSeconds,
				0, 3, 0.1, "%.1f s", value -> config.photoPreviewSeconds = value);
		photo.slider("photoPreviewDistance", config.photoPreviewDistance,
				defaults.photoPreviewDistance, 1, 8, 0.5, "%.1f", value -> config.photoPreviewDistance = value);
		photo.toggle("photoClipboard", config.photoClipboard, defaults.photoClipboard,
				value -> config.photoClipboard = value);

		final ConfigPage server = root.page(Component.translatable("vrcamera.config.server"), null, OPTION);
		server.toggle("photoReplaceOldest", config.photoReplaceOldest, defaults.photoReplaceOldest,
				value -> config.photoReplaceOldest = value);
		server.toggle("showOthersPhotos", config.showOthersPhotos, defaults.showOthersPhotos,
				value -> config.showOthersPhotos = value);
		server.toggle("showCustomPhotos", config.showCustomPhotos, defaults.showCustomPhotos,
				value -> config.showCustomPhotos = value);
		server.toggle("shareCamera", config.shareCamera, defaults.shareCamera,
				value -> config.shareCamera = value);
		server.toggle("serverCameras", config.serverCameras, defaults.serverCameras,
				value -> config.serverCameras = value);
		server.slider("othersCameras", config.othersCameras, defaults.othersCameras, 0, 16, 1,
				"%.0f", value -> config.othersCameras = value);

		final ConfigPage motion = root.page(Component.translatable("vrcamera.config.motion"), null, OPTION);
		motion.slider("aimHeight", config.aimHeight, defaults.aimHeight, 0, 1, 0.05, "%.2f",
				value -> config.aimHeight = value);
		motion.slider("faceDistance", config.faceDistance, defaults.faceDistance, 0, 4, 0.25,
				"%.2f", value -> config.faceDistance = value);
		motion.slider("positionLag", config.positionLag, defaults.positionLag, 0, 2, 0.05, "%.2f s",
				value -> config.positionLag = value);
		motion.slider("lookLag", config.lookLag, defaults.lookLag, 0, 1, 0.01, "%.2f s",
				value -> config.lookLag = value);
		motion.slider("turnLag", config.turnLag, defaults.turnLag, 0.1, 4, 0.1, "%.1f s",
				value -> config.turnLag = value);
		motion.slider("turnDeadzone", config.turnDeadzone, defaults.turnDeadzone, 0, 90, 1, "%.0f°",
				value -> config.turnDeadzone = value);
		motion.slider("leadRoom", config.leadRoom, defaults.leadRoom, 0, 1, 0.05, "%.2f s",
				value -> config.leadRoom = value);
		motion.slider("leadRoomMax", config.leadRoomMax, defaults.leadRoomMax, 0, 3, 0.1, "%.1f",
				value -> config.leadRoomMax = value);
		motion.toggle("keepCentered", config.keepCentered, defaults.keepCentered,
				value -> config.keepCentered = value);
		motion.toggle("groupShots", config.groupShots, defaults.groupShots,
				value -> config.groupShots = value);
		motion.slider("groupShotsReach", config.groupShotsReach, defaults.groupShotsReach, 2, 16,
				0.5, "%.1f", value -> config.groupShotsReach = value);
		motion.slider("orbitSpeed", config.orbitSpeed, defaults.orbitSpeed, 0, 60, 1, "%.0f°/s",
				value -> config.orbitSpeed = value);
		motion.slider("droneSpeed", config.droneSpeed, defaults.droneSpeed, -30, 30, 1, "%.0f",
				value -> config.droneSpeed = value);
		motion.toggle("speedFov", config.speedFov, defaults.speedFov,
				value -> config.speedFov = value);

		final ConfigPage collision = root.page(Component.translatable("vrcamera.config.collision"), null, OPTION);
		collision.slider("collisionRadius", config.collisionRadius, defaults.collisionRadius,
				0.05, 0.5, 0.01, "%.2f", value -> config.collisionRadius = value);
		collision.slider("collisionMargin", config.collisionMargin, defaults.collisionMargin,
				0, 0.5, 0.01, "%.2f", value -> config.collisionMargin = value);
		collision.slider("softOcclusionTime", config.softOcclusionTime, defaults.softOcclusionTime,
				0, 2, 0.05, "%.2f s", value -> config.softOcclusionTime = value);
		collision.slider("occlusionRatio", config.occlusionRatio, defaults.occlusionRatio,
				0.1, 0.9, 0.05, "%.2f", value -> config.occlusionRatio = value);
		collision.slider("occlusionCutTime", config.occlusionCutTime, defaults.occlusionCutTime,
				0.1, 5, 0.1, "%.1f s", value -> config.occlusionCutTime = value);

		final ConfigPage director = root.page(Component.translatable("vrcamera.config.director"), null, OPTION);
		director.toggle("directorManual", config.directorManual, defaults.directorManual,
				value -> config.directorManual = value);
		director.selector("aimView", AimView.values(), config.aimView, defaults.aimView,
				value -> config.aimView = value);
		director.selector("pace", Pace.values(), config.pace, defaults.pace,
				value -> config.pace = value);
		director.selector("transition", Transition.values(), config.transition, defaults.transition,
				value -> config.transition = value);
		director.slider("blendChance", config.blendChance, defaults.blendChance, 0, 1, 0.05, "%.2f",
				value -> config.blendChance = value);
		director.slider("minShotTime", config.minShotTime, defaults.minShotTime, 0, 15, 0.5,
				"%.1f s", value -> config.minShotTime = value);
		director.slider("manualHoldSeconds", config.manualHoldSeconds, defaults.manualHoldSeconds,
				0, 120, 1, "%.0f s", value -> config.manualHoldSeconds = value);
		director.toggle("events", config.events, defaults.events, value -> config.events = value);
		director.toggle("menuShotChat", config.menuShotChat, defaults.menuShotChat,
				value -> config.menuShotChat = value);
		director.toggle("customInRotation", config.customInRotation, defaults.customInRotation,
				value -> config.customInRotation = value);
		director.toggle("povHome", config.povHome, defaults.povHome, value -> config.povHome = value);
		director.slider("povHomeSeconds", config.povHomeSeconds, defaults.povHomeSeconds, 10, 300, 5,
				"%.0f s", value -> config.povHomeSeconds = value);

		final ConfigPage shots = root.page(Component.translatable("vrcamera.config.shots"), null, OPTION);
		for (final ShotType type : ShotType.values()) {
			if (type == ShotType.CUSTOM) {
				continue;
			}
			final ShotConfig shot = config.shot(type);
			final String name = type.name().toLowerCase(Locale.ROOT);
			final ConfigPage group = shots.page(Component.translatable("vrcamera.shot." + name),
					Component.translatable("vrcamera.shot." + name + ".tooltip"), SHOT_FIELD);
			addShot(group, shot, type.defaults(), true, type.turnsToAim());
		}

		final ConfigPage presets = root.page(Component.translatable("vrcamera.config.presets"), null, OPTION);
		presets.description = Component.translatable("vrcamera.config.presets.description");
		final ShotConfig presetDefaults = CameraConfig.defaultPreset();
		for (int i = 0; i < config.presets.size(); i++) {
			final MutableComponent title = Component.translatable("vrcamera.config.preset", i + 1);
			if (i == config.activePreset) {
				title.append(" \u25CF");
			}
			final ConfigPage group = presets.page(title, null, SHOT_FIELD);
			addShot(group, config.presets.get(i), presetDefaults, false, true);
		}

		return new ConfigPageScreen(parent, root, () -> {
			root.save();
			if (config.pace != pace) {
				config.pace.apply(config);
			}
			config.save();
		});
	}

	/**
	 * @param regular if this is a shot of the director, and not one placed by hand
	 */
	private static void addShot(
			ConfigPage group, ShotConfig shot, ShotConfig defaults, boolean regular, boolean aims) {
		group.toggle("enabled", shot.enabled, defaults.enabled, value -> shot.enabled = value);
		group.slider("weight", shot.weight, defaults.weight, 0, 3, 0.1, "%.1f",
				value -> shot.weight = value);

		group.slider("azimuth", shot.azimuth, defaults.azimuth, regular ? 0 : -180, 180, 1, "%.0f°",
				value -> shot.azimuth = value);
		group.slider("elevation", shot.elevation, defaults.elevation, -80, 85, 1, "%.0f°",
				value -> shot.elevation = value);
		group.slider("distance", shot.distance, defaults.distance, 0.5, 20, 0.1, "%.1f",
				value -> shot.distance = value);
		group.slider("fov", shot.fov, defaults.fov, 20, 110, 1, "%.0f°", value -> shot.fov = value);
		group.slider("minDuration", shot.minDuration, defaults.minDuration, 1, 120, 0.5, "%.1f s",
				value -> shot.minDuration = value);
		group.slider("maxDuration", shot.maxDuration, defaults.maxDuration, 1, 180, 0.5, "%.1f s",
				value -> shot.maxDuration = value);
		group.toggle("aimTurn", shot.aimTurn != null ? shot.aimTurn : aims, aims,
				value -> shot.aimTurn = value);
	}

	private static void addPalette(ConfigPage page, CameraConfig config) {
		final List<String> names = new ArrayList<>();
		names.add(Palettes.MAP_COLORS);
		names.addAll(Palettes.names());
		final String current = Palettes.selected();
		if (!names.contains(current)) {
			names.add(current);
		}
		page.choice("photoPalette", names, current, Palettes.BUILT_IN,
				name -> name.isEmpty() ? Component.translatable("vrcamera.option.photoPalette.map") :
						Component.literal(name), name -> config.photoPalette = name);
	}

	private static void addOutputSize(ConfigPage page, CameraConfig config) {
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
		page.choice("outputSize", sizes, current, sizes.getFirst(),
				size -> size[0] > 0 ? Component.literal(size[0] + "×" + size[1]) :
						Component.translatable("vrcamera.option.outputSize.auto"), size -> {
					config.outputWidth = size[0];
					config.outputHeight = size[1];
					if (size[0] > 0) {
						OutputWindow.setSize(size[0], size[1]);
					}
				});
	}
}
