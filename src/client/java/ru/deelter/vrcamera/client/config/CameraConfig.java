package ru.deelter.vrcamera.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;
import org.jetbrains.annotations.NotNull;
import ru.deelter.vrcamera.Vrcamera;
import ru.deelter.vrcamera.client.shot.ShotType;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class CameraConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("vrcamera.json");

	private static final int VERSION = 8;
	private static CameraConfig current;
	public int version = VERSION;
	/**
	 * show the camera view on the desktop mirror while the camera is on
	 */
	public boolean forceMirror = true;
	public Marker marker = Marker.MODEL;
	/**
	 * show the name of the current shot next to the dot
	 */
	public boolean markerLabel = true;
	/**
	 * size of the dot
	 */
	public double markerSize = 14;
	/**
	 * show the camera icon and the distance to the camera in the headset
	 */
	public boolean indicator = true;
	/**
	 * a few words over the hotbar on what to press to work the camera of a player at a screen
	 */
	public boolean hints = true;
	/**
	 * if the camera of a player at a screen holds still while they jump
	 */
	public JumpSteady jumpSteady = JumpSteady.SERIES;
	/**
	 * if the camera of a player at a screen swings around them when they turn. Off, it stays where it is in the
	 * world: a player who looks around is not a reason to move
	 */
	public boolean followTurns = false;
	/**
	 * degrees per second the drone circles the player. Where it flies is set like for any other shot
	 */
	public double droneSpeed = 6.0;
	/**
	 * The camera of a player at a screen stays where the shot has it also behind blocks, and shows the player
	 * through a round hole in them. And how many blocks across half of that hole is
	 */
	public boolean seeThrough = false;
	public double seeThroughRadius = 2.0;
	/**
	 * 0: the hole the player is seen through has a clean edge, up to 1: it fades out in dots
	 */
	public double seeThroughSoftness = 0.0;
	/**
	 * the hole the player is seen through is a whole circle. Off it ends at their feet: below them is the ground in
	 * front of them, cut open by the picture that begins behind what is in the way
	 */
	public boolean seeThroughFullCircle = true;
	/**
	 * if the director of a player at a screen leaves out the shots from close by and from the ground
	 */
	public boolean calmShots = true;
	/**
	 * if the player was told once which keys work the camera
	 */
	public boolean introShown = false;
	/**
	 * if the player was told once that a recording of both windows has the sound of the game twice
	 */
	public boolean soundHintShown = false;
	/**
	 * size of the camera icon
	 */
	public double indicatorSize = 1.0;
	/**
	 * how far a camera flies that is thrown by hand, 0 = it can't be thrown
	 */
	public double throwPower = 1.3;
	/**
	 * seconds the camera a player at a screen holds needs to catch up with where they look, 0 = at once
	 */
	public double holdLag = 0.1;
	/**
	 * how much the camera a player at a screen holds shakes while it is turned away from them, 0 = not at all
	 */
	public double holdShake = 0.3;
	/**
	 * the camera looks right at the player all the time: it does not aim ahead of where they go, and does not
	 * turn to them a moment late. In every mode, and while a player at a screen holds it
	 */
	public boolean keepCentered = false;
	/**
	 * How much a dropped camera turns its lens to the player while it comes to rest, in the physics mode.
	 * 0 = it lies however it fell, 1 = it looks right at the player
	 */
	public double physicsAim = 0.75;
	/**
	 * how much a camera held in the hand sways with breath and steps, in the physics mode. 0 = steady
	 */
	public double physicsShake = 1.0;
	/**
	 * how hard hands and feet hit a dropped camera, in the physics mode. 0 = they pass through it
	 */
	public double kickPower = 1.0;
	/**
	 * under water the camera of the physics mode films wider, sinks with a slow roll and leaves bubbles
	 */
	public boolean underwaterLook = true;
	/**
	 * Seconds to point at a dropped camera and hold the button, for it to fly into the hand.
	 * 0 = it can't be pulled
	 */
	public double pullSeconds = 1.25;
	public PullStyle pullStyle = PullStyle.TELEKINESIS;
	/**
	 * How much a camera held in the hand is steadied against trembling and twitching of that hand.
	 * 0 = not at all, 1 = as much as it gets
	 */
	public double handStabilize = 0.6;
	/**
	 * the arm that holds the camera is not drawn in the picture, unless the camera looks at the player
	 */
	public boolean hideHoldingArm = true;
	/**
	 * a second screen on top of a camera that is near the player with its lens to them, to see the selfie
	 */
	public boolean selfieScreen = true;
	/**
	 * the camera of the physics mode can be put on the own head by holding it there
	 */
	public boolean attachToSelf = true;
	/**
	 * the colour behind the entities with the green screen on, as #RRGGBB
	 */
	public String chromaColor = "#00B140";
	/**
	 * where the camera films to without VR: into the game window, or into a window of its own for OBS
	 */
	public ScreenOutput screenOutput = ScreenOutput.SCREEN;
	/**
	 * the hotbar, hearts, food, boss bars and titles in the window of the camera, for a stream
	 */
	public boolean cameraHud = true;
	/**
	 * the player list in the window of the camera, while the player holds the key for it
	 */
	public boolean cameraTab = true;
	/**
	 * the big map of Xaero's World Map fills the picture of the camera while it is open, as the player sees it
	 */
	public boolean mapFullScreen = true;
	/**
	 * every open menu but the chat fills the picture of the camera as the player sees it, in place of the screen
	 * in front of them filmed over their shoulder
	 */
	public boolean menusFullScreen = false;
	/**
	 * pictures per second in the window of the camera, 0 = as many as the game draws
	 */
	public double outputFps = 60;
	/**
	 * chunks the picture of the camera reaches at most, 0 = as far as the player sees
	 */
	public double cameraRenderDistance = 0;
	/**
	 * pixels the picture of a camera with a window of its own has, 0 = as many as the game window. Set with
	 * /vrcam screen size
	 */
	public int outputWidth = 0;
	public int outputHeight = 0;
	public int[] outputWindowPlace = {};
	public boolean outputWindowFull = false;
	/**
	 * how large the screen with an open menu is that stands in front of the player for the camera, 1 = as it comes
	 */
	public double menuSize = 1.0;
	/**
	 * blocks around the player in which entities are filmed with the green screen on, 0 = all of them
	 */
	public double chromaDistance = 32;
	public double cameraLabelDistance = 48;
	public String filmPlayer = "";
	public String filmWith = "";
	/**
	 * other players close by are filmed together with the one the camera films
	 */
	public boolean groupShots = true;
	/**
	 * blocks around the player in which others are filmed with them
	 */
	public double groupShotsReach = 6.0;
	/**
	 * voices of a voice chat mod are heard the way the camera looks, as loud as the player hears them
	 */
	public boolean voiceFromCamera = false;
	public boolean freeAutoSwitch = true;
	public double freeAutoSwitchAngle = 35;
	public double freeAutoSwitchSeconds = 0.2;
	/**
	 * blocks from the head to the camera up to which the selfie screen is shown
	 */
	public double selfieDistance = 3.0;
	/**
	 * blocks the picture of a held camera that looks at the player is taken ahead of the hand, for the fist of the
	 * player model not to cover the lens. 0 takes it at the hand
	 */
	public double selfieLensAhead = 0.15;
	/**
	 * the camera can be pulled in every mode, not only in the physics mode
	 */
	public boolean pullAllModes = true;
	/**
	 * a taken photo comes out of the camera as a sheet. Without this it is only saved
	 */
	public boolean photoSheet = true;
	/**
	 * show the photos other players pinned, on servers that share them
	 */
	public boolean showOthersPhotos = true;
	/**
	 * Show the pictures other players loaded from the internet instead of taking them in the game. Off, a black
	 * sheet stands in for them and the picture is not fetched
	 */
	public boolean showCustomPhotos = false;
	/**
	 * let the players around see where the camera is, on servers that share that
	 */
	public boolean shareCamera = true;
	/**
	 * the set of free cameras that is open, empty for the usual one. Changed with /cam set
	 */
	public String cameraSet = "";
	/**
	 * if a server may give the player free cameras
	 */
	public boolean serverCameras = true;
	public double othersCameras = 3;
	public PhotoGesture photoGesture = PhotoGesture.SAME_HAND;
	/**
	 * seconds the button of the photo gesture has to be held
	 */
	public double photoHoldSeconds = 1.0;
	/**
	 * how much the picture on a sheet is lifted, 0 = as it was taken, 1 = most. Only the sheet, not the file
	 */
	public double photoBrightness = 0.3;
	/**
	 * How large the pixels of the picture on a sheet are made: 0 = not at all, 1 = as few pixels as it gets.
	 * Without a palette of the player they are in the colours of a map. Only the sheet, not the file
	 */
	public double photoPixels = 0.0;
	/**
	 * the name of the palette in config/vrcamera/palettes a photo on a sheet is made of, empty for the colours of
	 * a map. Only the sheet, not the file
	 */
	public String photoPalette = "justparchment8";
	/**
	 * on a server, a photo pinned over the limit of the player takes off their oldest pinned one
	 */
	public boolean photoReplaceOldest = false;
	/**
	 * the click of a photo and the whirr of printing it, of this player and of the others. Off they are still
	 * heard by the others
	 */
	public boolean photoSounds = true;
	/**
	 * if a photo a player at a screen looks at for a moment is shown large at the side of the screen
	 */
	public boolean photoPreview = true;
	/**
	 * seconds a photo is looked at before it is shown large
	 */
	public double photoPreviewSeconds = 0.5;
	/**
	 * blocks from which a photo that is looked at is shown large
	 */
	public double photoPreviewDistance = 3.0;
	public boolean photoClipboard = true;
	/**
	 * the director shows the menu shot for the chat as well, like for an inventory
	 */
	public boolean menuShotChat = true;
	/**
	 * show what the director is doing on the hud
	 */
	public boolean debugOverlay = false;
	/**
	 * which buttons of the camera the pause menu has
	 */
	public boolean pauseMode = true;
	public boolean pauseOutput = true;
	public boolean pauseSettings = true;
	public boolean pauseChroma = true;
	public boolean pauseSets = true;
	public boolean pausePalettes = true;
	public boolean pauseMenu = true;
	/**
	 * where on the body the camera aims, 0 = feet, 1 = head
	 */
	public double aimHeight = 0.6;
	/**
	 * seconds the camera needs to catch up with its target position
	 */
	public double positionLag = 0.35;
	/**
	 * Blocks. A camera closer than this aims at the face, one twice as far at the body, and in between it blends.
	 * 0 = always the body
	 */
	public double faceDistance = 1.25;
	/**
	 * seconds the camera aim needs to catch up with the player
	 */
	public double lookLag = 0.12;
	/**
	 * seconds the camera needs to swing around when the player turns
	 */
	public double turnLag = 1.1;
	/**
	 * degrees the player can turn before the camera starts to swing around
	 */
	public double turnDeadzone = 16;
	/**
	 * widen the fov at high speeds
	 */
	public boolean speedFov = true;
	/**
	 * seconds the camera aims ahead of a moving player, that leaves room in the frame in front of them. 0 = off
	 */
	public double leadRoom = 0.25;
	/**
	 * most the aim moves away from the player because of leadRoom, in player sizes
	 */
	public double leadRoomMax = 0.8;
	/**
	 * blocks the camera keeps away from walls
	 */
	public double collisionRadius = 0.15;
	public double collisionMargin = 0.12;
	/**
	 * seconds the camera ignores something thin passing between it and the player, like a tree or post. 0 = off
	 */
	public double softOcclusionTime = 0.35;
	/**
	 * a shot gets replaced when walls push the camera closer than this fraction of its distance...
	 */
	public double occlusionRatio = 0.45;
	/**
	 * ...for this many seconds
	 */
	public double occlusionCutTime = 0.6;
	/**
	 * the pace that was picked last. Picking one sets the lengths of the shots and how readily the camera moves,
	 * which can all be changed after that: this only says where they came from
	 */
	public Pace pace = Pace.DEFAULT;
	public Transition transition = Transition.AUTO;
	/**
	 * chance for a smooth swing instead of a hard cut, when transition is "auto"
	 */
	public double blendChance = 0.6;
	/**
	 * seconds a shot stays at least, before the director may replace it because the situation changed
	 */
	public double minShotTime = 4.0;
	/**
	 * if the director leaves it to the player when the shot changes
	 */
	public boolean directorManual = false;
	/**
	 * what the director does while the player draws a bow, a crossbow or a trident
	 */
	public AimView aimView = AimView.TARGET;
	/**
	 * seconds the director keeps a hand placed camera, before it takes over again
	 */
	public double manualHoldSeconds = 30;
	/**
	 * degrees per second
	 */
	public double orbitSpeed = 10;
	/**
	 * special shots for dying and for long falls
	 */
	public boolean events = true;
	/**
	 * hand placed shots, the active one is used by the follow mode
	 */
	public List<ShotConfig> presets = new ArrayList<>();
	public int activePreset = 0;
	/**
	 * also use the hand placed shots in the director rotation
	 */
	public boolean customInRotation = false;
	public boolean povHome = false;
	public double povHomeSeconds = 60;
	public Map<String, ShotConfig> shots = new LinkedHashMap<>();
	private ShotConfig custom;

	/**
	 * @return a hand placed shot as it is before it was placed anywhere: in front of the player
	 */
	@NotNull
	public static ShotConfig defaultPreset() {
		return new ShotConfig(1.0, 0, 5, 4.0, 70, 8, 12);
	}

	private static String key(ShotType type) {
		return type.name().toLowerCase(Locale.ROOT);
	}

	public static CameraConfig current() {
		if (current == null) {
			current = load();
		}
		return current;
	}

	/**
	 * @return the file the settings are kept in
	 */
	public static Path file() {
		return PATH;
	}

	/**
	 * reads the settings from their file again
	 */
	public static CameraConfig reload() {
		current = load();
		return current;
	}

	private static CameraConfig load() {
		CameraConfig config = null;
		if (Files.exists(PATH)) {
			try (final Reader reader = Files.newBufferedReader(PATH)) {
				final JsonObject json = GSON.fromJson(reader, JsonObject.class);
				config = GSON.fromJson(json, CameraConfig.class);
				if (config != null && !json.has("version")) {

					config.version = 1;
				}
			} catch (Exception e) {
				Vrcamera.LOGGER.error("VRCamera: failed to read {}, using defaults", PATH, e);
			}
		}
		if (config == null) {
			config = new CameraConfig();
		}
		config.fillDefaults();
		config.migrate(config.version);
		config.save();
		return config;
	}

	/**
	 * @return settings of the shot, for the hand placed shot those of the active one
	 */
	public ShotConfig shot(ShotType type) {
		if (type == ShotType.CUSTOM) {
			return preset();
		}
		return shots.computeIfAbsent(key(type), key -> type.defaults());
	}

	/**
	 * @return the active hand placed shot
	 */
	public ShotConfig preset() {
		return presets.get(activePreset);
	}

	/**
	 * @return the settings in use
	 */

	private void fillDefaults() {
		if (shots == null) {
			shots = new LinkedHashMap<>();
		}

		shots.values().removeIf(shot -> shot == null);

		shots.keySet().removeIf(name -> Arrays.stream(ShotType.values()).noneMatch(type -> key(type).equals(name)));
		if (presets == null) {
			presets = new ArrayList<>();
		}
		presets.removeIf(preset -> preset == null);
		if (presets.isEmpty()) {
			presets.add(custom != null ? custom : defaultPreset());
		}
		custom = null;
		activePreset = Math.clamp(activePreset, 0, presets.size() - 1);

		if (transition == null) {
			transition = Transition.AUTO;
		}
		if (pace == null) {
			pace = Pace.DEFAULT;
		}
		if (screenOutput == null) {
			screenOutput = ScreenOutput.SCREEN;
		}
		if (pullStyle == null) {
			pullStyle = PullStyle.TELEKINESIS;
		}
		if (marker == null) {
			marker = Marker.DOT;
		}

		for (final ShotType type : ShotType.values()) {
			shot(type);
		}
	}

	/**
	 * Moves values that are still at a default that turned out badly on to the new default. Values that were
	 * changed by the player stay as they are.
	 *
	 * @param from version of the file that was read
	 */
	private void migrate(int from) {
		if (from < 2) {

			for (final ShotConfig preset : presets) {
				if (preset.azimuth == 0 && preset.elevation == 5 && preset.distance == 2.5) {
					preset.distance = defaultPreset().distance;
				}
			}

			final ShotConfig menu = shot(ShotType.MENU);
			if (menu.azimuth == 155) {
				menu.azimuth = ShotType.MENU.defaults().azimuth;
			}
		}
		if (from < 3 && pullSeconds == 2.0) {

			pullSeconds = 1.25;
		}
		if (from < 4 && marker == Marker.DOT) {
			marker = Marker.MODEL;
		}
		if (from < 6 && throwPower == 1.0) {

			throwPower = 1.3;
		}
		if (from < 7) {
			final ShotConfig menu = shot(ShotType.MENU);
			if (menu.azimuth == 138 && menu.distance == 1.7 && menu.fov == 55) {
				final ShotConfig now = ShotType.MENU.defaults();
				menu.azimuth = now.azimuth;
				menu.distance = now.distance;
				menu.fov = now.fov;
			}
		}
		if (from < 5) {

			if (minShotTime == 2.5) {
				minShotTime = 4.0;
			}
			if (orbitSpeed == 14) {
				orbitSpeed = 10;
			}
			if (manualHoldSeconds == 20) {
				manualHoldSeconds = 30;
			}
			if (turnLag == 0.9) {
				turnLag = 1.1;
			}
			if (turnDeadzone == 12) {
				turnDeadzone = 16;
			}
			if (handStabilize == 0.5) {
				handStabilize = 0.6;
			}
			longer(ShotType.SHOULDER, 6, 11);
			longer(ShotType.FRONT, 5, 9);
			longer(ShotType.ORBIT, 8, 14);
			longer(ShotType.FLYBY, 4, 8);
			longer(ShotType.CRANE, 6, 10);
			longer(ShotType.LOW, 4, 7);
			longer(ShotType.HANDS, 4, 7);
			longer(ShotType.DUEL, 4, 8);
			longer(ShotType.POV, 5, 10);
			longer(ShotType.MENU, 6, 10);
		}
		if (from < 8) {
			shot(ShotType.FLYBY).enabled = false;
		}
		version = VERSION;
	}

	/**
	 * gives a shot the length it has by default now, if it still has the one it had before
	 */
	private void longer(ShotType type, double oldMin, double oldMax) {
		final ShotConfig shot = shot(type);
		if (shot.minDuration == oldMin && shot.maxDuration == oldMax) {
			shot.minDuration = type.defaults().minDuration;
			shot.maxDuration = type.defaults().maxDuration;
		}
	}

	/**
	 * @return if the picture of the camera has a size of its own, and not the one of the game window
	 */
	public boolean hasOutputSize() {
		return outputWidth > 0 && outputHeight > 0;
	}

	public void save() {
		try (final Writer writer = Files.newBufferedWriter(PATH)) {
			GSON.toJson(this, writer);
		} catch (IOException e) {
			Vrcamera.LOGGER.error("VRCamera: failed to write {}", PATH, e);
		}
	}
}
