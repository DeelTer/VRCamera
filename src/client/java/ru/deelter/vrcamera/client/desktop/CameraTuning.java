package ru.deelter.vrcamera.client.desktop;

import ru.deelter.vrcamera.client.shot.ShotType;

import java.util.List;
import java.util.Locale;

/**
 * What one free camera does its own way. Null is as the settings say: a camera kept before there was any of this
 * has all of it null, and an older version of the mod reads past it
 */
public final class CameraTuning {
	/**
	 * the shots a free camera can film instead of standing where it was put
	 */
	public static final List<ShotType> SHOTS = List.of(ShotType.SHOULDER, ShotType.FRONT, ShotType.ORBIT,
			ShotType.FLYBY, ShotType.CRANE, ShotType.LOW, ShotType.DRONE);
	public static final double LEAST_FOV = 10.0;
	public static final double MOST_FOV = 120.0;
	public static final double LONGEST_ZOOM = 600.0;
	public static final String LOOP_SMOOTH = "smooth";
	public static final String LOOP_SNAP = "snap";

	/**
	 * field of view the camera zooms to once it films, from its own one. Null to stay at its own
	 */
	public Double zoomTo;
	/**
	 * seconds the zoom takes
	 */
	public Double zoomSeconds;
	/**
	 * if the zoom goes on over and over: {@link #LOOP_SMOOTH} back the same way, {@link #LOOP_SNAP} jumping back to
	 * where it started. Null to zoom once
	 */
	public String zoomLoop;
	/**
	 * how much the camera sways, as if it were held: 0 to 1
	 */
	public Double shake;
	/**
	 * degrees the picture is tilted, -180 to 180
	 */
	public Double roll;
	/**
	 * if the camera starts to film when the player looks at it
	 */
	public Boolean gaze;
	/**
	 * if the camera films with the green screen
	 */
	public Boolean chroma;
	/**
	 * the shot the camera films the way the director does, following the player, one of {@link #SHOTS} in small
	 * letters. Null to stand where it was put
	 */
	public String shot;

	boolean isEmpty() {
		return zoomTo == null && zoomSeconds == null && zoomLoop == null && shake == null && roll == null && gaze == null &&
				chroma == null && shot == null;
	}

	/**
	 * @return the shot the camera films, null for none
	 */
	public ShotType shotType() {
		if (shot == null) {
			return null;
		}
		return SHOTS.stream().filter(type -> type.name().equalsIgnoreCase(shot)).findFirst().orElse(null);
	}

	public void setShot(ShotType type) {
		shot = type == null ? null : type.name().toLowerCase(Locale.ROOT);
	}

	/**
	 * Puts what can't be right back into range: a file written by hand, or by a broken version, may hold anything.
	 * What is not a number at all is as the settings say
	 */
	void sanitize() {
		zoomTo = within(zoomTo, LEAST_FOV, MOST_FOV);
		zoomSeconds = within(zoomSeconds, 0.0, LONGEST_ZOOM);
		shake = within(shake, 0.0, 1.0);
		if (!LOOP_SMOOTH.equals(zoomLoop) && !LOOP_SNAP.equals(zoomLoop)) {
			zoomLoop = null;
		}
		roll = within(roll, -180.0, 180.0);
		if (shotType() == null) {
			shot = null;
		}
	}

	static Double within(Double value, double least, double most) {
		return value == null || !Double.isFinite(value) ? null : Math.clamp(value, least, most);
	}
}
