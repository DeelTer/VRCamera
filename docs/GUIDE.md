# VRCamera user guide

[Back to README](../README.md) · [Русская версия](GUIDE_RU.md)

Controls and settings for VR and PC. For PC setup, see [PC](#pc).

**For VR:** turn on **Show Playermodel** in Vivecraft (VR Settings → Playermodel Settings). Without it your
character is missing from the camera's picture.

All camera distances scale with the player's `scale` attribute. The mod is translated into English, Russian,
Ukrainian, German, French, Spanish, Brazilian Portuguese and Simplified Chinese.

## Controls

| Action                      | Key     | In the headset                                    |
|-----------------------------|---------|---------------------------------------------------|
| Switch mode                 | `F8`    | button in the pause menu                          |
| Next shot                   | `F9`    | "VR Camera..." screen                             |
| Hold the current shot       | `F10`   | "VR Camera..." screen                             |
| Next own angle              | `F7`    | "VR Camera..." screen                             |
| Take a photo                | `F6`    | bind it to a controller button, or `/vrcam photo` |
| Bring camera to me          | unbound | "VR Camera..." screen                             |
| New own angle / free camera | `N`     | "VR Camera..." screen                             |
| Delete own angle            | —       | "VR Camera..." screen                             |
| Steer the PC camera         | `G`     | PC only                                           |
| Turn the held camera/photo  | `R`     | PC only, while holding one                        |
| Fly to the next free camera | unbound | PC only                                           |
| Debug overlay               | unbound | "VR Camera..." screen                             |
| VR Camera menu              | unbound | radial menu or a controller button                |
| Settings                    | unbound | "VR Camera..." screen                             |

Keys are regular Minecraft key bindings. Rebind them in the controls settings, or bind them to controller
buttons in SteamVR. They work while the game window has focus and no menu is open, so someone at the computer
can run the camera for the player in the headset.

### Commands

You can also use `/vrcam`, which supports tab completion. The command runs on the client and needs no
permissions.

| Command                                           | What it does                                                                                                                                                    |
|---------------------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `/vrcam`, `/vrcam status`                         | prints what the debug overlay shows                                                                                                                             |
| `/vrcam off`, `director`, `follow`, `physics`     | switches to that mode                                                                                                                                           |
| `/vrcam mode`                                     | next mode                                                                                                                                                       |
| `/vrcam next`                                     | next shot                                                                                                                                                       |
| `/vrcam hold`                                     | holds or releases the current shot                                                                                                                              |
| `/vrcam shot <name>`                              | shows a shot: `shoulder`, `front`, `orbit`, `flyby`, `crane`, `low`, `hands`, `duel`, `death`, `fall`, `pov`, `menu`, `custom`. Turns the director on if needed |
| `/vrcam summon`                                   | brings the camera to you                                                                                                                                        |
| `/vrcam photo`                                    | takes a photo                                                                                                                                                   |
| `/vrcam load <address> [true]`                    | puts a picture from the internet on a sheet; with `true` in your photo palette and pixel size                                                                                                                     |
| `/vrcam palette [use <name\|map>]`                | opens the palette screen (also the **Photo palette** button in the pause menu), `use` picks one (`map` = map colours); `add <lospec link>` fetches one from lospec.com, `folder` opens the folder                          |
| `/vrcam preset next`, `new`, `delete`             | own angles                                                                                                                                                      |
| `/vrcam preset <number>`                          | picks an own angle, counted from 1                                                                                                                              |
| `/vrcam debug`                                    | debug overlay                                                                                                                                                   |
| `/vrcam settings`                                 | settings screen                                                                                                                                                 |
| `/vrcam pace alpha`, `default`, `faster`          | sets the pace of the director, see Settings                                                                                                                     |
| `/vrcam screen director`, `follow`, `free`, `off` | the camera without VR, in the game window                                                                                                                       |
| `/vrcam screen steer`                             | take the camera over with the keys you walk with, or give it back                                                                                               |
| `/vrcam chroma`                                   | green screen on or off                                                                                                                                          |
| `/vrcam reload`                                   | reads the settings file again                                                                                                                                   |

Mode, shot and preset commands in the table above control the Vivecraft camera and require Vivecraft. For PC
cameras, use `/vrcam screen` and the `/cam` shortcuts in [PC](#pc).

`/vrcam shot` shows a shot even if it is disabled or does not fit the situation. It lasts as long as usual,
then the director carries on. To keep that shot, follow it with `/vrcam hold`.

In the headset there is no keyboard. Two ways to reach all of this from VR:

- **Radial menu.** Every key above can be put into Vivecraft's radial menu: VR Settings → Radial Menu..., click a
  slot and pick the key from the "VR Camera" group. Keys without a keyboard key work there as well. Good ones to
  have at hand: Hold current shot, Next shot, Switch camera mode, Bring camera to me, Take a photo. Or just one:
  **Open VR Camera menu**, the screen with all of them.
- **Controller buttons.** The same keys show up in the SteamVR controller bindings of Vivecraft and can be bound
  to a button directly.

Vivecraft's Quick Commands take the `/vrcam` commands too. They then show up under **Commands** in the pause
menu, and each can be bound to a controller button in SteamVR.

## Camera in your hands

These controls work in all VR modes.

**Grab and place.** Hold interact near the camera. On release, Follow saves its position relative to you;
Director holds that angle for `manualHoldSeconds`; Physics drops it. Director and Follow remember the position
and keep aiming at the player.

**Throw.** Swing and release. A swing above 2.5 blocks/s throws the camera; `throwPower` controls the strength
(0 disables it). This also works with the ordinary Vivecraft camera while the mod is off.

**Pull.** Look at the camera and point a hand towards it. After the controller buzzes, hold interact.
The camera accelerates towards your hand over `pullSeconds` (default 1.25 s) and stays held until you release.
Works from 1.5 to 64 blocks; a grounded camera rises in an arc.

- Release early in Physics: the camera keeps its momentum and falls.
- Release early in Director or Follow: it stays where it reached. Release before it moves: nothing happens.
- Swing as you release to throw it, in any mode.
- `pullStyle: "instant"` makes it arrive at once after the hold time.
- To avoid accidental grabs in Director or Follow, set `pullAllModes: false`.

**Bring camera to me** puts it within arm's reach for 20 seconds.
`handStabilize` smooths the recorded view without moving the model away from your hand (0 disables it).
The holding arm is hidden from the recording except in selfies; disable this with `hideHoldingArm: false`.

### Own angles

You can keep several hand-placed angles. Placing the camera by hand always writes into the active one.

- **New angle** copies the active one and makes the copy active. Then place the camera.
- **Next own angle** cycles through them, the camera flies over.
- **Delete angle** removes the active one. The last one stays.

The usual sequence is: New angle → Bring camera to me → grab, place, let go.

## Physics mode

For found footage and horror, this mode makes the camera an object you hold.

- Hold it, and it films where your hand points. In the headset it looks like the Vivecraft camera with a screen.
- Let go, and it falls, bounces and tumbles. It keeps the speed of your hand, so you can throw it.
- Let go slowly right above a block, and it is put down: it stays as you held it and films where you aimed it.
- A camera on the ground needs a fast swing of the hand to be hit. Reaching for it does not knock it away.
- While it comes to rest it turns its lens towards you and stays tilted. Without that it would film the ground or
  the sky most of the time. `physicsAim` sets how much: 0 leaves it as it fell, 1 looks straight at you.
- Once it lies still it stops following you. Walk away and step into the picture.
- It bounces off mobs, boats and minecarts like off blocks. Landing on a boat or minecart, it rides along. You can
  drop it in the boat you sit in.
- Whoever walks into a lying camera kicks it away: you, a mob, a boat. A slow step does not.
- Hands and feet hit a dropped camera, in the air or on the ground: kick it, or keep it up like a volleyball. A
  camera falling onto a still hand bounces off it. Feet need full body tracking. `kickPower` sets how hard, 0 turns
  it off.
- A held camera sways with your breath, more with your steps, and jolts when you get hurt. `physicsShake` sets how
  much.
- When you die you drop it. It turns to get the body and the killer into the picture.
- On impact the zoom jolts, you hear the block and its dust flies. The dust only spawns behind the lens: you see
  it, the camera does not.
- It sinks slowly in water and lava. It keeps falling if the block below it is broken.
- Under water it films with a wider angle, also while you hold it. A sinking camera rolls slowly from side to side
  instead of tumbling, and leaves bubbles. `underwaterLook` turns this off.
- Further than 40 blocks away it comes back to you, Vivecraft hides a camera that far off.
- Switching the mode on puts the camera in front of your face for 20 seconds. If you do not pick it up, it falls.

**Putting the camera up.** In the physics mode the camera can not only be put down but put up as well. Hold it
right against something and let go slowly:

- **A wall or ceiling:** it stays there, turned the way you held it. It falls when the block breaks or it is hit.
- **A mob or player:** it rides along and sways while they walk, like in a hand (`physicsShake`). Near the head it
  turns and nods with the head, on the body with the body.
- **Your own forehead:** hold it to your head. It does not stick to the rest of your own body, to not catch by
  accident.

Take it off by grabbing it or by knocking it off.

A camera that sinks onto a fish, a squid, a dolphin or an axolotl is taken along by it, on its head. Whatever
the camera is put on makes its sound when that happens.

The director, own angles and events do not run in this mode.

## Shots

| Key        | What it does                                           | Picked more often                        |
|------------|--------------------------------------------------------|------------------------------------------|
| `shoulder` | from behind, over the shoulder                         | moving, flying, tight places             |
| `front`    | from the front, backing away; moves in while you stand | idle, walking                            |
| `orbit`    | slowly circles the player                              | idle, combat                             |
| `flyby`    | stands ahead on your path and pans as you pass, zoomed | running, flying, riding; off by default |
| `crane`    | rises high behind the player                           | open places, flying                      |
| `low`      | from the ground, looking up                            | combat, running                          |
| `hands`    | close-up of the hands                                  | mining, idle                             |
| `duel`     | over your shoulder at the opponent, both in frame      | combat with a target                     |
| `death`    | circles the dead player and pulls back                 | on death only                            |
| `fall`     | almost straight from above                             | on a long fall only                      |
| `pov`      | first person: right in front of the face               | where there is no room for anything else |
| `menu`     | close over the shoulder at an open menu                | while a menu is open                     |
| own        | an angle placed by hand                                | Follow mode                              |

## How the director works

The director adjusts shot choices and distances to your activity: idle, walking, running, flying, riding,
swimming, fighting or mining. Tight spaces favour closer angles.

Default distances for `shoulder`, `front` and `low` are 6, 6.2 and 5.6 blocks. Saved settings take precedence.

A shot changes when its timer ends, walls push the camera too close, a new activity begins, or you press `F9`.
Mining must last more than a second to trigger a change. Transitions are instant cuts or smooth fly-overs.
Similar consecutive shots are avoided, and the camera tries to keep your movement direction consistent between
shots. Teleports preserve the angle, except for the stationary `flyby`. `F10` holds the current shot and
suspends automatic changes and events.

**Combat.** Hitting a living entity (including with a controller swing), or being hurt by one, sets the target.
It clears after 5 seconds without fighting, on death or when too far away. Fall and fire damage do not count.

**Events:**

- Death: `death` until respawn, keeping the killer in frame when possible.
- Long fall: `fall` when falling with more than 6 blocks of air below; held for a second after landing.
- Elytra takeoff: increases the chance of `flyby` at the next change.
- Open menu: `menu` frames the player and menu over the shoulder with more space, or uses first person if
  neither side fits. `menuShotChat` includes chat. In VR, menus come from Vivecraft; PC uses the separate window.

If the shoulder covers the menu, lower the `menu` shot's `azimuth` (default 138; 180 is directly behind).
`leadRoom` leaves space ahead while moving; 0 centres the player.

On PC, `povHome` makes first person the main view, with occasional other shots; `povHomeSeconds` controls how
long it stays there. `/cam with Name` adds two-player shots.

## How the camera avoids blocks

- Eight rays go from the middle of the body to where the camera wants to be. If a block is in the way, the camera
  stops in front of it.
- It moves in at once and back out slowly.
- A thin obstacle, like a trunk or a post, is ignored for up to `softOcclusionTime` seconds if the camera itself
  stands in free space. It never enters a block.
- It stays out of lava and powder snow unless you are in them.
- Pushed too close for longer than `occlusionCutTime`, the director switches the angle.

The camera does not search for a route around obstacles. Instead, the director picks an angle from which you
can be seen.

With no room for any angle, like in a one-block tunnel, `pov` takes over. The camera stands a third of a block
in front of the face, not in the eyes: there it would see the head of the player model from inside. `distance`
of that shot sets how far in front.

## Photos

Hold the camera, then hold the other button of the same hand: the trigger while you grip the camera, or the
grip while you hold it with the trigger. The controller buzzes harder and harder, and after `photoHoldSeconds`
(1 by default) the shutter clicks. The next photo has to wait until the sheet of this one has left the camera.

`photoGesture` picks the gesture:

| Value          | Gesture                                                                                                                                           |
|----------------|---------------------------------------------------------------------------------------------------------------------------------------------------|
| `"same_hand"`  | the other button of the hand that holds the camera. Needs SteamVR; found by what else that button is bound to, so it has to be bound to something |
| `"other_hand"` | bring the other hand to the camera and hold its interact button. To pass the camera over, hold on with the second hand and let go with the first  |
| `"off"`        | key and command only                                                                                                                              |

Without a free hand, or when the camera is not held: `F6`, a controller button you bound to it, or `/vrcam
photo`. Photos work in every mode while the camera is on.

- The photo is what the camera films at that moment, in full size, saved to `screenshots/vrcamera`. The mod never
  deletes these.
- The shutter clicks and the view jolts for a moment. The jolt is not in the photo.
- A sheet with the photo slides out below the camera, hangs there for a moment, then flutters to the ground. You
  see it in the headset and in the recording. Other players see it only on servers with the photo-sharing plugin.
- `photoSheet: false` only saves the photo.

### Sheets

- **Developing.** A fresh sheet is blank, the picture comes through over a few seconds.
- **Pick up.** Reach for a sheet and hold the interact button, like with the camera. The other hand can take it
  out of the first the same way.
- **Throw.** Let go while moving your hand.
- **Pin.** Hold the back of the sheet against a block and let go slowly: it sticks there, turned the way you held
  it. Upright, on its side for a portrait, or at an angle; within 7° of straight it is made straight. Signs and
  banners work too, and on a head, standing sign or banner the sheet follows the way that is turned. Pick it up
  again to move it.
- **Icon.** A sheet that falls or lies around has an icon with the distance, like the camera. Pinned ones do not.
- **Fire and lava** burn a sheet.
- **Coming off.** When the block a sheet is pinned to is broken, it falls. An explosion blows sheets off and away,
  each a bit differently. A sheet that came off is loose again: pin it again or it is forgotten.
- **Kept or not.** Only pinned sheets are kept: they are there again the next time you play this world. A sheet
  you left lying is forgotten when its chunk unloads or you leave, and at most 12 lie around at once. The photo
  itself stays in `screenshots/vrcamera` either way.

Sheets work while the camera is off as well.

Pinned sheets and their small pictures are kept per world in `vrcamera/sheets`. When a singleplayer world is
deleted, its folder there is removed at the next game start. Folders of servers stay: a server that is gone
cannot be told from one you are just not on. If a picture is missing from the folder, its sheet is dropped.

### Pictures from the internet

`/vrcam load <address>` puts a picture from the web on a sheet and drops it in front of you; add `true` after
the address and it is put in your photo palette and pixel size, like a photo. From there it is
a sheet like any other: pick it up, pin it.

- PNG, JPEG or the first frame of a GIF, up to 8 MB, `http` and `https` only.
- The picture is cut from its middle to the nearest shape a sheet can have: 16:9, square or 9:16.
- The file as it was downloaded is kept in `screenshots/vrcamera/custom`.
- Only your own game opens the address, and the site sees your IP address, like in a browser. Other players never
  get the address, only the small picture the server made of it.

On a server such a sheet is marked as custom. Other players see a black sheet labelled "Picture hidden by your
settings", with the setting to turn on below it, in its place, and their game does not download the picture,
unless they turned `showCustomPhotos` on. It is off by default: custom pictures are not photos of the game and
can show anything.

The mark is set by the client that loads the picture. It keeps honest players apart from the rest; it is not a
guard against someone who changes their game to lie about it. The server can't tell a screenshot from any
other picture.

The server decides who may: the permission `vrcamera.custom`, which everyone has by default, and
`custom-pictures` in the plugin's config, which turns it off for all. `/vrcamsync purgecustom` removes every
pinned custom picture.

### Sharing photos on a server

On a server that runs the **VRCamera** plugin (Paper), pinned sheets are shared: everyone with the mod sees
them, and they stay when you log off. The plugin jar is built together with the mod,
`vrcamera-paper-plugin-<version>.jar` in `build/libs/`. Put it into the server's `plugins` folder. Players
without the mod see nothing and are not affected.

- Pinned sheets are kept by the server and stay.
- Loose sheets, in a hand, falling or lying around, are shown to the others too, but only held in the server's
  memory: at most 8 per player, gone when their owner leaves, changes the world or after 10 minutes untouched.
- Anyone in VR can pick up a loose sheet of someone else. It is theirs from then on, and they can pin it.
- A player who is not in VR takes a photo of what they see with the photo key (`F6`). The sheet drops in front of
  them. They can't pick it up again, a player in VR can. They keep at most 3 lying around, older ones go.
- You take your own sheets off. Others' sheets only if the server lets you.
- When the block a sheet is pinned to is broken or blown up, it falls for everyone.
- The server may refuse a pin: too many of your own, too many in that spot, or too fast. The sheet then comes off
  again and a message says why.
- `showOthersPhotos: false` shows only your own. Yours are still shared.
- Players within 32 blocks see your camera where it is, in your hand or flying, with a camera icon and your name over
  it.
  `shareCamera: false` hides it from them.
- A player with the mod who is not in VR sees the pinned sheets and the cameras too, but can't pick anything up.

What keeps it light:

- A client is told about a sheet in a few dozen bytes when it comes within 32 blocks. The picture itself is only
  fetched within 16 blocks, and dropped from memory beyond 24.
- Pictures travel as JPEG, 256 pixels across, about 10 KB. Each is fetched once and then kept on disk in
  `vrcamera/remote`, at most 1000 of them.
- At most 48 shared pictures are in memory at once, the nearest ones.
- The server sends a player 4 pictures per second at most.

Server settings, `plugins/VRCamera/config.yml`:

| Setting                          | Default       | Meaning                                                                                                                                                              |
|----------------------------------|---------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `limits.per-player`              | `64`          | sheets one player may have pinned; a player can turn on `photoReplaceOldest` in their mod to have the oldest taken off instead of a refusal. Permission `vrcamera.pin.unlimited` (ops) skips every pin limit |
| `limits.per-chunk`               | `24`          | sheets in one chunk, of all players together                                                                                                                         |
| `limits.loose-per-player`        | `8`           | loose sheets of one player the others see; `0` keeps them to their owner                                                                                             |
| `limits.loose-minutes`           | `10`          | minutes after which an untouched loose sheet is gone                                                                                                                 |
| `limits.total`                   | `20000`       | sheets on the whole server                                                                                                                                           |
| `limits.image-bytes`             | `20000`       | largest picture a client may send                                                                                                                                    |
| `limits.pin-cooldown-ms`         | `1500`        | wait between two pins of a player                                                                                                                                    |
| `photos.cooldown-seconds`        | `3`           | wait between two photos of a player; their camera click is not passed on sooner. `0`: no wait |
| `anyone-takes-off`               | `false`       | `true` lets everyone take off anyone's sheets                                                                                                                        |
| `custom-pictures`                | `true`        | `false`: nobody may put up pictures from the internet                                                                                                                |
| `worlds.mode`, `worlds.list`     | `deny`, empty | the worlds photos can be pinned and shared in. `deny`: everywhere but in the listed worlds. `allow`: only in the listed ones. Photos already hanging there stay      |
| `photos-protect-blocks`          | `true`        | `true`: a block with a photo on it is not blown up, burned, pushed by a piston or decayed. Players still break it. Lets anyone make a block blast-proof with a photo |
| `range.send`, `range.forget`     | `32`, `48`    | blocks in which clients are told about sheets, and after which they forget them                                                                                      |
| `network.images-per-second`      | `4`           | pictures sent to one player per second                                                                                                                               |
| `cameras.share`, `cameras.range` | `true`, `32`  | show players' cameras to the others, and within how many blocks                                                                                                      |
| `cameras.free-through-blocks`    | `false`       | `false`: a PC player's free camera stops at blocks instead of flying through them |
| `cameras.free-range`             | `64`          | blocks a free camera gets away from its player, it is pulled along beyond that. `0`: any distance |
| `mod.min-version`                | `2.1.3`       | the oldest version of the mod players may have; an older one does not know the camera rules |
| `mod.kick-outdated`              | `true`        | `true`: players with an older mod are kicked; `false`: only told |
| `mod.outdated-message`           | see config    | what they are kicked or told with; `%min%` is the version |

Permissions: `vrcamera.pin` (everyone), `vrcamera.photo.nocooldown`, `vrcamera.camera.unrestricted`,
`vrcamera.remove.others`, `vrcamera.admin` (all four: operators).
Who may take a photo of someone else off (`vrcamera.remove.others`, or everyone with `anyone-takes-off`) may also
throw it away with Delete or Backspace while holding it.
No filming in some place, like a game arena: `/vrcamsync camera deny <player>` and `allow`, or
`CameraApi.setCameraAllowed(player, false)` from a plugin. The camera turns off and no photos are taken.
These rules are kept by the player's mod: they stop ordinary players, not a modified client.
Players: `/vrcamphotos` lists your pinned photos by page, with a button to take each off; click the coordinates
for the command to go there. Shown as well when you hit the limit.

Commands: `/vrcamsync stats`, `/vrcamsync purge <player>` (pinned and loose photos of a player),
`/vrcamsync purgenear <blocks>`, `/vrcamsync reload`.

What protects the server and the other players:

- Every picture is unpacked and packed again by the server. No client ever receives bytes another client sent,
  only a plain JPEG the server made. Its size in pixels is checked before it is unpacked.
- A sheet has to be within reach of the player who pins it, on a block that is there. Its size comes from the
  picture, not from what the client claims.
- A client may send 10 messages per second. One that keeps flooding is ignored for a minute.
- Pictures are only handed out for sheets the client was told about.
- The client checks what a server sends the same way, and only takes pictures it asked for.

What it does not do: judge what is in a picture. A player can pin any screenshot of the game. For that there
are the commands above, the limits and `showOthersPhotos`.

## PC

Vivecraft is optional on PC. Director, Follow and Free cameras work without a headset. Press `F8` to cycle Off
→ Director → Follow → Free, or use `/vrcam screen <mode>`. `F9` changes the shot and `F10` holds it. Physics
and hand gestures require VR.

**Separate window for OBS.** Use `/vrcam screen window` to open the VRCamera window while keeping your normal
view in Minecraft. Capture it with OBS's Window Capture. `/vrcam screen here` puts the camera view back in
the game window. Both options are also in the pause menu and settings.

- Works on Minecraft 1.21.4, 1.21.8 and 1.21.11 with OpenGL. Shaders are not supported.
- A second view costs FPS. `outputFps` limits the camera's frame rate (default 60); lower it to reduce the load.
- Render resolution follows the Minecraft window; the camera window controls the aspect ratio and display size.
  For a full 1080p capture, make both windows large enough. A tall, narrow camera window gives a portrait view.
- `F11` in the camera window toggles borderless fullscreen. Its monitor, position and size are remembered.
  `/vrcam screen resetwindow` brings it back to the game monitor if it goes out of reach.
  `/vrcam screen size 2560 1440` gives the picture and the window exactly that many pixels, also on a smaller
  monitor: a recording program gets as many pixels as the window has. `/vrcam screen size auto` undoes it.
- Closing the camera window or leaving the world turns the PC camera off.
- The camera keeps rendering when Minecraft loses focus or is minimized, including with Dynamic FPS.
- Recording both windows? Both carry the game's sound. Turn off audio capture for one of them in your recording
  program, or the sound doubles.
- Open menus appear on a screen in front of your character, filmed over the shoulder. `menuSize` sets its size;
  `menuShotChat` includes chat. In tight spaces the camera can use your first-person view, including the HUD.

**Move the camera.** Click its window to take control; return to Minecraft to release it. You can also press `G`
in Minecraft or use `/vrcam screen steer`. Movement keys move the camera, jump/sneak change height and the wheel
zooms. Director keeps your angle for `manualHoldSeconds`; Follow keeps it until you change it.

With a separate window, you can also aim at the camera model and hold right-click to grab it. It follows your
look smoothly; the wheel changes its distance. Release to place it, or swing your view as you release to throw
it (`throwPower`). While aiming at or holding a camera, right-click is reserved for it.
`R` turns the held camera around to film what you look at. Press again to turn it back; when you let go it
always turns back to you.

**Free cameras.** These stay where you put them and film in the direction you chose. Up to 26 cameras, named
A–Z, are saved per world and dimension. Entering Free mode selects a camera within 64 blocks, or creates one
at your eyes if none is nearby.

| Action                                | Control                                                                 |
|---------------------------------------|-------------------------------------------------------------------------|
| Add a camera                          | `N`, `/cam add`, or `/vrcam screen free` again                          |
| Cut to a camera                       | left-click its model, `/cam show B`, or `1`–`9` for A–I in the camera window |
| Tune one camera, it films from the start right after | `/cam tune B zoom 70 30 5` (from fov 70 to 30 in 5 s), `zoom to 100 3` (on from where it is now, so a second zoom carries on the first), `zoom off`, `loop smooth` (zooms there and back over and over, `loop snap` jumps back instead, `loop off`; each way takes the zoom seconds, 5 if not set), `fov 60`, `shot front` (films that shot like the director, following you; `shot off` stands still again), `shake 0.5`, `roll 10`, `gaze on/off/default`, `chroma on/off/default`, `reset`; `/cam tune B` alone films it from the start again |
| List of the free cameras | `/cam list`, or the button in the free cameras screen: film, fly to, open the window of each |
| Open the window of the camera that films, also one that films a shot behind you | the unbound key for it, or ⚙ in `/cam list` |
| Name a camera | `/cam name B Face` (shown after the letter), `/cam name B` to clear; or in its window |
| Tune one camera in a window | sneak and click it with the use key; held longer it is taken as usual |
| Hide the cameras of other players | `/vrcam others off`, back with `/vrcam others on` |
| Next camera within 64 blocks          | `F7` or `/cam next`                                                     |
| Fly to the next camera                | `/cam fly` or the unbound fly-to-next key                               |
| Bring the active camera to your eyes  | the unbound summon key                                                  |
| Remove all saved cameras in the world | `/cam clear` or `/vrcam screen clear`                                   |

Grab and place free cameras with right-click. Let one go while it touches a mob, a boat, a minecart or another player
and it rides on that, turning with it, until you grab or fly it again. Thrown ones glide and slow down; after travelling
48 blocks they
are removed, unless it is the last camera. `cameraLabelDistance` controls label visibility; 0 hides labels.

When steering a free camera, movement keys fly it, sprint speeds it up and the mouse turns it. `Esc` releases
the mouse in the camera window; click to capture it again. Mod key bindings work in both windows. Press `H` in
the camera window to cycle framing guides: thirds, golden ratio, golden spiral, halves, a 9:16 crop, 90%/80% safe frames
and
off. Guides appear while steering and disappear when you release the camera.

**Camera sets.** A set is a separate group of free cameras for the same place. Pause menu → Free cameras: switch
sets, make or delete one, copy a set to the clipboard and paste one a friend sent. The same as `/cam set`,
`/cam export` and `/cam import <name>`. An unbound key cycles through the sets.

**Smart switching.** With several free cameras, look towards one briefly to make it active. Configure this with
`freeAutoSwitch`, `freeAutoSwitchAngle` and `freeAutoSwitchSeconds`. A manually selected camera stays active
until you look at another.

**Film a friend.** `/cam follow Name` makes Director and Follow film that player instead of you; `/cam follow`
returns to you. `/cam with Name` adds occasional shots of you together; `/cam with` clears the partner.
Names are saved as `filmPlayer` and `filmWith`. Free cameras keep their own framing.

**Photos and multiplayer.** `F6` photographs the active camera, or your view if cameras are off. The photo sheet
comes out of the active camera; with cameras off it hangs in front of you for a few seconds, then falls.
Aim at a photo and hold right-click to take it: the wheel moves it nearer or farther, `R` rotates it a quarter
turn. Hold it against a block and release to pin it; release in the air and it falls. Your photos lying around
have an icon with the distance. Look at a photo for half a second and it is shown large at the side of the
screen, from up to 3 blocks away (`photoPreview`, `photoPreviewSeconds`, `photoPreviewDistance`); it is not in the camera's picture. On Windows the image is also copied to the clipboard (`photoClipboard`).
On servers with the plugin, others can see your active camera within 48 blocks of you, subject to the server's
sharing range. `shareCamera` disables sharing; `othersCameras` limits visible cameras from others (default 3, 0 hides
all).

**Green screen.** `/vrcam chroma` shows entities on a solid background (`chromaColor`, default `#00B140`).
The pause-menu button cycles green, red, blue, your configured colour and off. Entities use daylight lighting;
the world, weather, particles, block entities, vignette and entity shadows are hidden. `chromaDistance` limits
the range (default 32 blocks, 0 means unlimited). Only the camera output is affected; your game or headset view
stays normal. Shaders and Fabulous graphics are not supported.

## Director by hand

Play in first person and cut to the camera yourself, shot by shot, like a live director.

1. Settings → **PC** → where the picture goes: **game window**.
2. Settings → **Director** → **Director: shots by hand only**: on.
3. `F4` — your view ↔ the camera. `F9` — next shot.

With a camera window instead of the game window it works the same: `F4` then shows your own view in the camera
window, and the camera again.

The director then never changes the shot by itself. It only leaves a shot the camera can't see you from.

Straight to a shot, without going around: bind the keys **Shot: over the shoulder / front / orbit / fly-by** in
Controls, or type `/cam shot front`. Every shot is offered after `/cam shot `.

| Command            | What it does                                    |
|--------------------|-------------------------------------------------|
| `/cam toggle`      | your view ↔ the camera                          |
| `/cam shot`        | next shot                                       |
| `/cam shot <name>` | that shot, turning the director on if it is off |
| `/cam manual`      | by hand on/off                                  |

Commands are what a stream tool like Streamer.bot can send for you.

## Figura avatars

Optional. With [Figura](https://modrinth.com/mod/figura) installed ([NoFigura](https://modrinth.com/mod/nofigura) on 1.21.8 and
1.21.11), the eyes of your avatar can look into the PC
camera: for 2.5 seconds after a cut
to another free camera, and now and then while the camera is closer than 8 blocks and in front of your face.

Eyes belong to the avatar, so its script moves them. The mod only tells it where to look, through the global
`vrcamera`:

1. Install Figura next to VRCamera: [Figura](https://modrinth.com/mod/figura) on 1.21.4, [NoFigura](https://modrinth.com/mod/nofigura) on 1.21.8 and 1.21.11.
2. Add one of the two snippets to the script of your avatar.
3. Reload the avatar and turn the camera on.

With the [Gaze](https://github.com/Bitslayn/FOX-Gaze) library, where `tracking` is what `gaze:newGaze()` gave you:

```lua
events.tick:register(function()
  local lens = vrcamera and vrcamera:getLookTarget()
  if lens then
    tracking:setTargetOverride(lens)
  end
end, "VRCameraEyes")
```

With eyes you move yourself, put your own path to them:

```lua
function events.render()
  local look = vrcamera and vrcamera:getLookOffset()
  local x = look and math.clamp(look.x / 60, -1, 1) or 0
  local y = look and math.clamp(look.y / 60, -1, 1) or 0
  models.model.Head.Eyes:setPos(-x, y, 0)
end
```

`getLookTarget()` is the position of the lens, `getLookOffset()` is degrees to the right and up from where the
head faces. Both are `nil` when there is nothing to look at. There are also `isFilming()` and `getCameraPos()`.

Only your own avatar gets answers, and only in your own game: enough for a recording. For other players to see
the eyes move, send them with a ping. The camera in a VR hand is not covered.

## Marker, icon and debug overlay

**Marker.** The Vivecraft camera model with its screen shows where the camera is in the headset. It is not in the
recording. `marker` picks `"model"`, `"dot"` (a red dot with `REC` and the name of the shot) or `"none"`.

**Camera icon.** A camera icon with the distance in blocks, like a waypoint: seen through walls, same size at any
distance, in both eyes. When the camera is out of view the icon sticks to the edge of the view on that side. It is
hidden while the camera is closer than 1.2 blocks and in first person. Not in the recording. `indicator` toggles
it, `indicatorSize` sets the size.

**Debug overlay.** Shows what the camera is doing, right on the HUD.

| Line                        | Meaning                                                                            |
|-----------------------------|------------------------------------------------------------------------------------|
| `VRCamera DIRECTOR`         | mode; `(waiting for VR)` VR is not running; `(parked 12s)` waiting to be picked up |
| `shot: ORBIT left 3.2/9.5s` | shot, side, how long it runs and will run; `HOLD` when held                        |
| `why: time, blend`          | why this shot was picked and how the camera got there                              |
| `context: RUN tight`        | situation; `tight` place; `event FALL`                                             |
| `blocked: 0.4s`             | how long walls have been pushing the camera in                                     |
| `arm: 100%`                 | how much of its distance the camera has; `(looking past)` a thin obstacle          |
| `fov`, `speed`, `scale`     | field of view, your speed, your size                                               |
| `target: Zombie`            | combat target                                                                      |

Reasons in `why`:

| Reason                     | When                                                                   |
|----------------------------|------------------------------------------------------------------------|
| `start`                    | first shot after turning on or VR coming back                          |
| `time`                     | time was up                                                            |
| `blocked`                  | walls pushed the camera in                                             |
| `finished`                 | the shot ended on its own: `flyby` you left, `duel` the target is gone |
| `now COMBAT`               | something new started                                                  |
| `unfit for SWIM`           | the shot does not fit the new situation                                |
| `key`                      | Next shot was pressed                                                  |
| `teleport`                 | teleport during `flyby`                                                |
| `event FALL`, `event over` | an event started or ended                                              |
| `manual`                   | placed by hand or an own angle was picked                              |

## Settings

**In the game.** Open it from the "VR Camera..." screen, or from the mod list with Mod Menu.
The first page has the groups of settings, and buttons to open the settings file and read it again.
Point at the name of a setting to see what it does. The round arrow puts a setting back to its default, Shift + click goes through the choices backwards.
Every number has a slider, so you can adjust it without typing in VR. Done or `Esc` on the first page
applies your changes, Cancel drops them.

**File.** `config/vrcamera.json`, created on first start. It is read again when the camera is switched on from Off,
and by `/vrcam reload`.

### General

| Field | Default | Meaning |
|---|---|---|
| `hints` | `true` | Short hints over the hotbar on how to work the camera: what to press while you point at it, hold it or steer it. Only in the game window, never in the picture of the camera. |
| `indicator`              | `true`          | camera icon with the distance                                                                                                                                                 |
| `indicatorSize`          | `1.0`           | size of the icon                                                                                                                                                              |
| `throwPower`             | `1.3`           | throw range multiplier in every mode, 0 = no throwing                                                                                                                         |
| `chromaColor`            | `"#00B140"`     | colour behind the entities with the green screen on                                                                                                                           |
| `chromaDistance`         | `32`            | blocks around you in which entities are filmed with the green screen on, 0 = all of them                                                                                      |
| `debugOverlay`           | `false`         | debug overlay on the HUD                                                                                                                                                      |
| `pauseMode`, `pauseOutput`, `pauseSettings`, `pauseChroma`, `pauseSets`, `pausePalettes`, `pauseMenu` | `true` | which camera buttons the pause menu has, each on its own |

### PC

| Field | Default | Meaning |
|---|---|---|
| `screenOutput`           | `"screen"`      | without VR: `"screen"` films into the game window, `"window"` into a window of its own                                                                                        |
| `outputWidth`, `outputHeight` | `0` | size of the camera picture in pixels, 0 = as the window |
| `outputFps`              | `60`            | pictures per second in the window of the camera, 0 = as many as the game draws                                                                                                |
| `cameraRenderDistance` | `0` | chunks the camera picture reaches, its fog ends there; 0 = as far as you see |
| `cameraHud`              | `true`          | hotbar, hearts, food, boss bars and titles in the camera's own window too; no crosshair, chat or menus |
| `cameraTab` | `true` | while you hold Tab, the player list is in the camera's own window too |
| `mapFullScreen` | `true` | while the big map of Xaero's World Map is open, the camera shows it over its whole picture |
| `menusFullScreen` | `false` | every open menu but the chat fills the camera picture, instead of the screen filmed over your shoulder |
| `jumpSteady` | `"series"` | If the camera goes up and down with a player who jumps. In a row: it goes along with a single jump and holds still from the second one in a row. Always: it holds still for every jump. |
| `followTurns` | `false` | On, the camera goes around the player when they turn, to stay behind or in front of them. Off, it keeps its place in the world: looking around is no reason for it to move. |
| `holdLag`                | `0.1`           | seconds the camera held with the right mouse button takes to follow the look; higher is smoother, 0 = at once |
| `holdShake` | `0.3` | the held camera turned away with R shakes like a body cam: with steps, a jolt when hurt; 0 = off |
| `calmShots` | `true` | The director leaves out the shots from close by and from the ground: from the front and the low angle. They are the first to end up in a tree or a slope. |
| `seeThrough` | `false` | The camera stays where the shot has it also when blocks are in the way, and shows the player through a round hole in them. Only in the camera window. The world is drawn once more while the hole is open. |
| `seeThroughRadius` | `2.0` | Blocks across half of the hole around the player. |
| `seeThroughSoftness`     | `0.0`           | edge of the hole you are seen through behind blocks (`seeThrough`): 0 clean, up to 1 fading out in dots |
| `seeThroughFullCircle` | `true` | the see-through hole is a whole circle; off: it ends at your feet |
| `menuSize`               | `1.0`           | size of the screen with an open menu that stands in front of your character for the camera                                                                                    |
| `filmPlayer`, `filmWith` | empty           | Player to film, and a partner to include in shots                                                                                                                             |
| `voiceFromCamera`        | `false`         | Simple Voice Chat and Plasmo Voice: voices are heard from the camera, as loud as before |

### VR

| Field | Default | Meaning |
|---|---|---|
| `forceMirror`            | `true`          | show the camera picture in the game window while the camera is on                                                                                                             |
| `marker`                 | `"model"`       | `"model"`, `"dot"` or `"none"`                                                                                                                                                |
| `markerLabel`            | `true`          | name of the shot next to the dot                                                                                                                                              |
| `markerSize`             | `14`            | size of the dot                                                                                                                                                               |
| `hideHoldingArm`         | `true`          | keep the arm that holds the camera out of the picture, except in a selfie                                                                                                     |
| `attachToSelf`           | `true`          | the camera can be put on your own head by holding it there                                                                                                                    |
| `selfieScreen`           | `true`          | a second screen on top of the camera while it is near you with its lens to you, in your hand or wherever you put it. Only in the headset, costs no FPS                        |
| `selfieDistance`         | `3.0`           | blocks from your head to the camera up to which the selfie screen is shown                                                                                                    |
| `selfieLensAhead` | `0.15` | blocks ahead of the hand the held camera films from while it looks at you, so the fist of your model does not cover the lens; 0 = at the hand |
| `handStabilize`          | `0.6`           | steadying of a held camera, 0 = off, 1 = most                                                                                                                                 |
| `pullStyle`              | `"telekinesis"` | `"telekinesis"`: the camera comes to the hand for as long as the button is held, and stays where it got to if you let go. `"instant"`: hold the button, then it comes at once |
| `pullSeconds`            | `1.25`          | seconds the camera takes to come to the hand, 0 = no pulling                                                                                                                  |
| `pullAllModes`           | `true`          | `false` = pulling only in Physics                                                                                                                                             |
| `kickPower`              | `1.0`           | Physics: how hard hands and feet hit a dropped camera, 0 = they pass through                                                                                                  |
| `physicsAim`             | `0.75`          | Physics: how much a dropped camera turns to the player, 0 to 1                                                                                                                |
| `physicsShake`           | `1.0`           | Physics: sway of a held camera, 0 = off                                                                                                                                       |
| `underwaterLook`         | `true`          | Physics: wider angle, slow roll and bubbles under water                                                                                                                       |
| `photoGesture`           | `"same_hand"`   | `"same_hand"`, `"other_hand"` or `"off"`                                                                                                                                      |
| `photoHoldSeconds`       | `1.0`           | seconds the button of the photo gesture is held, 0 = at once                                                                                                                  |

### Free cameras

| Field | Default | Meaning |
|---|---|---|
| `freeAutoSwitch`         | `true`          | Switch to the free camera you look towards                                                                                                                                    |
| `freeAutoSwitchAngle`    | `35`            | Maximum angle from your gaze, in degrees                                                                                                                                      |
| `freeAutoSwitchSeconds`  | `0.2`           | How long to look towards a camera before switching                                                                                                                            |
| `cameraLabelDistance`    | `48`            | Free-camera label range in blocks; 0 hides labels                                                                                                                             |

### Photos

| Field | Default | Meaning |
|---|---|---|
| `photoSheet`             | `true`          | a taken photo comes out of the camera as a sheet; `false` only saves it                                                                                                       |
| `photoBrightness`        | `0.3`           | how much the picture on a sheet is brightened, 0 = as taken, 1 = most. New photos only; the saved file is not changed                                                         |
| `photoPixels`            | `0`             | pixel art on the sheet, in the colours of a map: 0 = off, 1 = fewest pixels (128 down to 32 along the longer side). New photos only; the saved file is not changed            |
| `photoPalette`           | `"justparchment8"` | the colours of the photo on a sheet: empty = map colours, otherwise the name of a file in `config/vrcamera/palettes` (HEX, GPL, PAL, TXT as on [lospec.com](https://lospec.com/palette-list)). The folder starts with five: `justparchment8` by JustJimmy, `carob-treat` by SurrealEmber, `gothic-bit` by HiroHi, `smoky-09` by green guy, `31` by catastrofie. Works with and without pixel art; the others see the sheet in your colours. New photos only |
| `photoSounds`            | `true`          | the click of a photo and the whirr of printing it, yours and of others. `false` mutes them for you; the others still hear yours                                               |
| `photoPreview` | `true` | PC: look at a photo for a moment and it is shown large at the side of the screen. Look away and it goes. Not in the picture of the camera |
| `photoPreviewSeconds` | `0.5` | How long you look at a photo before it is shown large |
| `photoPreviewDistance` | `3.0` | From how many blocks away a photo you look at is shown large |
| `photoClipboard`         | `true`          | Copy photos to the Windows clipboard                                                                                                                                          |

### Server

| Field | Default | Meaning |
|---|---|---|
| `photoReplaceOldest`     | `false`         | on a server, pinning over your limit takes off your oldest pinned photo |
| `showOthersPhotos`       | `true`          | show the photos other players pinned, on servers that share them                                                                                                              |
| `showCustomPhotos`       | `false`         | show the pictures other players loaded from the internet                                                                                                                      |
| `shareCamera`            | `true`          | let players around see your camera, on servers that share that                                                                                                                |
| `serverCameras` | `true` | A server with the plugin can give you free cameras at places worth filming from, a few per world. They become yours: move them, throw them away. Off: the server gives you none. |
| `othersCameras`          | `3`             | Maximum visible cameras from other players; 0 hides all                                                                                                                       |

### Motion

| Field | Default | Meaning |
|---|---|---|
| `aimHeight`    | `0.6`   | where to aim: 0 = feet, 1 = head                                                                  |
| `faceDistance` | `1.25`  | blocks; a camera closer than this aims at the face, twice as far at the body, 0 = always the body |
| `positionLag`  | `0.35`  | seconds to catch up with the wanted position                                                      |
| `lookLag`      | `0.12`  | seconds for the aim to catch up with the player                                                   |
| `turnLag`      | `1.1`   | seconds to swing around when the player turns                                                     |
| `turnDeadzone` | `16`    | degrees you can turn without moving the camera                                                    |
| `leadRoom`     | `0.25`  | seconds of movement the camera aims ahead, 0 = off                                                |
| `leadRoomMax`  | `0.8`   | limit of that offset, in player sizes                                                             |
| `keepCentered`           | `false`         | the camera looks right at you all the time: no lead room, no late turn, in every mode and while held |
| `groupShots`             | `true`          | other players close to you are filmed together with you: the camera steps back and aims between you, in VR too |
| `groupShotsReach`        | `6.0`           | blocks around you in which others join the group shot, in VR too |
| `orbitSpeed`        | `10`        | circling speed, degrees per second                                    |
| `droneSpeed` | `6.0` | Degrees per second the drone circles the player. 0 keeps it on one side, below 0 it goes the other way. |
| `speedFov`     | `true`  | wider field of view at high speed                                                                 |

### Collision

| Field | Default | Meaning |
|---|---|---|
| `collisionRadius`   | `0.15`  | gap between camera and walls, in blocks                         |
| `collisionMargin`   | `0.12`  | extra gap to a block in the way                                 |
| `softOcclusionTime` | `0.35`  | seconds a thin obstacle is ignored, 0 = off                     |
| `occlusionRatio`    | `0.45`  | part of the distance below which the camera counts as pushed in |
| `occlusionCutTime`  | `0.6`   | seconds pushed in before the angle changes                      |

### Director

| Field | Default | Meaning |
|---|---|---|
| `directorManual` | `false` | The director never changes the shot by itself: only you do, with the key for the next shot, the keys for single shots or /cam shot. It still leaves a shot the camera can't see the player from. |
| `aimView` | `"target"` | drawing a bow, crossbow or trident: `"off"`, `"target"` (over the shoulder, turns to what you aim at), `"first_person"` |
| `pace`              | `"default"` | the pace picked last: `"alpha"`, `"default"` or `"faster"`. See below |
| `transition`        | `"auto"`    | `"auto"`, `"cut"` or `"blend"` (fly-overs only)                       |
| `blendChance`       | `0.6`       | chance of a fly-over with `"auto"`                                    |
| `minShotTime`       | `4.0`       | least seconds before a change because the situation changed           |
| `manualHoldSeconds` | `30`        | how long the director keeps a hand-placed angle                       |
| `events`            | `true`      | special shots for death and falling                                   |
| `menuShotChat`           | `true`          | the `menu` shot for chat as well                                                                                                                                              |
| `activePreset`      | `0`         | number of the active own angle, counted from 0                        |
| `customInRotation`  | `false`     | own angles take part in the director's rotation                       |
| `povHome`           | `false`     | PC: stay mostly in first person, with occasional other shots          |
| `povHomeSeconds`    | `60`        | Seconds to stay in first person with `povHome`                        |

**Pace.** Three ready-made sets of values for how long shots last and how readily the camera moves. Pick one in
the settings ("Pace") or with `/vrcam pace <name>`:

| Pace      | For                                                           | Shots                                |
|-----------|---------------------------------------------------------------|--------------------------------------|
| `default` | YouTube, long videos: easy to follow, long pieces to cut from | 5–18 s, at least 4 s before a change |
| `faster`  | TikTok, shorts: more changes, less to cut from                | 4–16 s, at least 3 s                 |
| `alpha`   | the way the mod first came: short shots, many changes         | 4–14 s, at least 2.5 s               |

Picking a pace writes `minShotTime`, `orbitSpeed`, `manualHoldSeconds`, `turnLag`, `turnDeadzone`,
`handStabilize` and the `minDuration`/`maxDuration` of the shots, and overwrites what you set there by hand.
After that each of them can be changed on its own again.

### Per shot

`shots` has one entry per shot, `presets` lists the hand-placed angles.

| Field                        | Meaning                                                                    |
|------------------------------|----------------------------------------------------------------------------|
| `enabled`                    | use the shot or not                                                        |
| `weight`                     | relative odds                                                              |
| `azimuth`                    | degrees around the player: 0 in front, 180 behind. Left or right is random |
| `elevation`                  | degrees above the horizon                                                  |
| `distance`                   | blocks, for a player of regular size                                       |
| `fov`                        | field of view                                                              |
| `minDuration`, `maxDuration` | length of the shot in seconds                                              |
| `aimTurn`                    | on this shot the camera turns to what you aim at with a bow; empty = what suits the shot (all but `pov`, `menu`, `death`, `fall`) |

Exceptions:

- `flyby`: `distance` is how far ahead the camera stands, the angles are not used.
- `duel`: `azimuth` is measured from the direction to the opponent.
- own angles: `azimuth` is signed, −180 to 180, and not mirrored.

### What to change

| You see                                   | Change                                           |
|-------------------------------------------|--------------------------------------------------|
| The camera swings when you turn your head | raise `turnDeadzone` and `turnLag`               |
| The camera is sluggish                    | lower `positionLag`                              |
| Too many changes in tight places          | raise `occlusionCutTime`, lower `occlusionRatio` |
| The camera twitches near trees and posts  | raise `softOcclusionTime`                        |
| You disappear behind trees                | lower `softOcclusionTime` or set 0               |
| Shots are too short or too long           | `minDuration`, `maxDuration` of the shot         |
| You want only cuts or only fly-overs      | `transition`                                     |
| You are off-center when running           | `leadRoom: 0`                                    |
| The held camera shakes                    | raise `handStabilize`, lower `physicsShake`      |
| The hand catches the camera by accident   | `pullAllModes: false`                            |
| You don't like a shot                     | `enabled: false` on it                           |

## Headset off, VR gone

With Vivecraft's **Hotswitching** on, taking the headset off switches the game to non-VR. VR can also stop
when you turn it off or on a render error.

- The game window then shows plain first person. That is Vivecraft: without VR there is no handheld camera.
- The mod puts Vivecraft's settings back and waits. The mode is kept.
- When VR is back, the camera turns on again and starts with a new shot.
- Pressing `F8` while VR is off turns the camera off.

For streams, turn Hotswitching off so the game stays in VR and the camera keeps filming.

## Troubleshooting

| Symptom                                       | Cause and fix                                                                               |
|-----------------------------------------------|---------------------------------------------------------------------------------------------|
| "VR is not running"                           | VR is off in Vivecraft or the headset was not picked up                                     |
| "not available in seated mode"                | switch Vivecraft to standing                                                                |
| The game window is black                      | Desktop Mirror is OFF                                                                       |
| Your character is not in the camera's picture | turn on Show Playermodel in Vivecraft: VR Settings → Playermodel Settings                   |
| The window shows first person                 | `forceMirror` is off, or VR is not running right now                                        |
| No camera model in the headset                | check `marker`: `"model"` shows the Vivecraft camera, `"dot"` a red dot                     |
| The camera is behind you in `front`           | a bug, please report it                                                                     |
| You can't reach the camera                    | Bring camera to me, or pull it                                                              |
| "internal error, camera turned off"           | the mod caught its own error and stopped, to not throw you out of VR. See `logs/latest.log` |
| Keys do nothing                               | the game window has no focus, or a menu is open                                             |

## Known limits

- The mod uses Vivecraft's internal classes, not only its public API. A Vivecraft update can break it.
- The camera pose is one frame late: Vivecraft reads it before it runs the trackers.
- While the camera is on, the mod changes Vivecraft's camera field of view and mirror setting, and puts them back
  when it turns off. If Vivecraft saves its config in that time and the game crashes, the changed values stay in
  Vivecraft's file.
- While you look at the camera and point a hand at it, that hand's interact button belongs to the pull gesture.
- A pulled camera flies through walls.
- The body of a dead player disappears after about a second. The death shot keeps running until respawn.
