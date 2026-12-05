# Graph Report - VRCamera  (2026-12-05)

## Corpus Check
- 169 files · ~164,043 words
- Verdict: corpus is large enough that graph structure adds value.

## Summary
- 2531 nodes · 6993 edges · 103 communities (93 shown, 10 thin omitted)
- Extraction: 82% EXTRACTED · 18% INFERRED · 0% AMBIGUOUS · INFERRED: 1287 edges (avg confidence: 0.8)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `a591ff54`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- [[_COMMUNITY_Protocol|Protocol]]
- [[_COMMUNITY_.init|.init]]
- [[_COMMUNITY_RemoteCameras.java|RemoteCameras.java]]
- [[_COMMUNITY_DesktopGui.java|DesktopGui.java]]
- [[_COMMUNITY_ChromaKey|ChromaKey]]
- [[_COMMUNITY_PhotoStore|PhotoStore]]
- [[_COMMUNITY_Director|Director]]
- [[_COMMUNITY_.init|.init]]
- [[_COMMUNITY_SyncPlugin|SyncPlugin]]
- [[_COMMUNITY_CameraMixin|CameraMixin]]
- [[_COMMUNITY_PhotoSync|PhotoSync]]
- [[_COMMUNITY_Vive.java|Vive.java]]
- [[_COMMUNITY_Subject|Subject]]
- [[_COMMUNITY_SheetStore|SheetStore]]
- [[_COMMUNITY_.isEmpty|.isEmpty]]
- [[_COMMUNITY_DesktopCamera.java|DesktopCamera.java]]
- [[_COMMUNITY_DesktopCamera|DesktopCamera]]
- [[_COMMUNITY_.isCameraPicture|.isCameraPicture]]
- [[_COMMUNITY_PhotoSheet|PhotoSheet]]
- [[_COMMUNITY_CameraGrab|CameraGrab]]
- [[_COMMUNITY_CameraController|CameraController]]
- [[_COMMUNITY_PhotoAlbum|PhotoAlbum]]
- [[_COMMUNITY_CameraConfig|CameraConfig]]
- [[_COMMUNITY_PhotoPinEvent|PhotoPinEvent]]
- [[_COMMUNITY_SodiumSectionManagerMixin|SodiumSectionManagerMixin]]
- [[_COMMUNITY_EventHandler|EventHandler]]
- [[_COMMUNITY_SheetReach|SheetReach]]
- [[_COMMUNITY_.vrcamera$cutInPicture|.vrcamera$cutInPicture]]
- [[_COMMUNITY_.process|.process]]
- [[_COMMUNITY_ClientMixins|ClientMixins]]
- [[_COMMUNITY_.filmFree|.filmFree]]
- [[_COMMUNITY_.create|.create]]
- [[_COMMUNITY_VrcameraClient.java|VrcameraClient.java]]
- [[_COMMUNITY_OutputWindow|OutputWindow]]
- [[_COMMUNITY_Rig|Rig]]
- [[_COMMUNITY_.register|.register]]
- [[_COMMUNITY_.update|.update]]
- [[_COMMUNITY_.clamp|.clamp]]
- [[_COMMUNITY_CameraEffects|CameraEffects]]
- [[_COMMUNITY_OutputWindow|OutputWindow]]
- [[_COMMUNITY_Box|Box]]
- [[_COMMUNITY_VoiceEars.java|VoiceEars.java]]
- [[_COMMUNITY_CameraShutter|CameraShutter]]
- [[_COMMUNITY_LooseSheets|LooseSheets]]
- [[_COMMUNITY_Subject.java|Subject.java]]
- [[_COMMUNITY_CameraPull|CameraPull]]
- [[_COMMUNITY_DirectorPass.java|DirectorPass.java]]
- [[_COMMUNITY_.reach|.reach]]
- [[_COMMUNITY_.scale|.scale]]
- [[_COMMUNITY_DitheredBlocks|DitheredBlocks]]
- [[_COMMUNITY_PhotoList|PhotoList]]
- [[_COMMUNITY_.drawGuide|.drawGuide]]
- [[_COMMUNITY_VRCamera user guide|VRCamera user guide]]
- [[_COMMUNITY_Справочник VRCamera|Справочник VRCamera]]
- [[_COMMUNITY_ModePicker|ModePicker]]
- [[_COMMUNITY_SyncPlugin.java|SyncPlugin.java]]
- [[_COMMUNITY_.finishPin|.finishPin]]
- [[_COMMUNITY_VRCamera|VRCamera]]
- [[_COMMUNITY_AbstractTexture|AbstractTexture]]
- [[_COMMUNITY_VRPlayerModelMixin.java|VRPlayerModelMixin.java]]
- [[_COMMUNITY_.add|.add]]
- [[_COMMUNITY_Handle|Handle]]
- [[_COMMUNITY_Handle|Handle]]
- [[_COMMUNITY_.lines|.lines]]
- [[_COMMUNITY_.settings|.settings]]
- [[_COMMUNITY_Settings|Settings]]
- [[_COMMUNITY_Настройки|Настройки]]
- [[_COMMUNITY_VRCamera|VRCamera]]
- [[_COMMUNITY_PhotoPreview.java|PhotoPreview.java]]
- [[_COMMUNITY_Picture|Picture]]
- [[_COMMUNITY_.accept|.accept]]
- [[_COMMUNITY_SecondButton|SecondButton]]
- [[_COMMUNITY_Publishing VRCamera to CurseForge|Publishing VRCamera to CurseForge]]
- [[_COMMUNITY_.width|.width]]
- [[_COMMUNITY_.render|.render]]
- [[_COMMUNITY_HandStabilizer|HandStabilizer]]
- [[_COMMUNITY_ReleaseSafetyTests|ReleaseSafetyTests]]
- [[_COMMUNITY_GameFrame|GameFrame]]
- [[_COMMUNITY_GameFrame|GameFrame]]
- [[_COMMUNITY_.steady|.steady]]
- [[_COMMUNITY_.update|.update]]
- [[_COMMUNITY_SodiumCameraTimingMixin.java|SodiumCameraTimingMixin.java]]
- [[_COMMUNITY_.vrcamera$blowSheetsAway|.vrcamera$blowSheetsAway]]
- [[_COMMUNITY_KeyboardInputMixin.java|KeyboardInputMixin.java]]
- [[_COMMUNITY_.remove|.remove]]
- [[_COMMUNITY_.draw|.draw]]
- [[_COMMUNITY_SkyRendererAccessor.java|SkyRendererAccessor.java]]
- [[_COMMUNITY_MobAccessor.java|MobAccessor.java]]
- [[_COMMUNITY_Native|Native]]
- [[_COMMUNITY_EntityMixin.java|EntityMixin.java]]
- [[_COMMUNITY_Vrcamera.java|Vrcamera.java]]
- [[_COMMUNITY_release_plan.py|release_plan.py]]
- [[_COMMUNITY_.showCamera|.showCamera]]
- [[_COMMUNITY_VrCommands.java|VrCommands.java]]
- [[_COMMUNITY_Photos|Photos]]
- [[_COMMUNITY_Фото|Фото]]
- [[_COMMUNITY_Box.java|Box.java]]
- [[_COMMUNITY_Third party|Third party]]

## God Nodes (most connected - your core abstractions)
1. `DesktopCamera` - 127 edges
2. `CameraController` - 97 edges
3. `SyncPlugin` - 95 edges
4. `PhotoSheet` - 89 edges
5. `Subject` - 83 edges
6. `CameraConfig` - 66 edges
7. `PhotoAlbum` - 56 edges
8. `FreeCamera` - 53 edges
9. `Director` - 52 edges
10. `DroppedCamera` - 51 edges

## Surprising Connections (you probably didn't know these)
- `SyncPlugin` --references--> `LooseSheets`  [EXTRACTED]
  plugin/src/main/java/ru/deelter/vrcamera/sync/plugin/SyncPlugin.java → plugin/src/main/java/ru/deelter/vrcamera/sync/plugin/LooseSheets.java
- `PhotoList` --references--> `SyncPlugin`  [EXTRACTED]
  plugin/src/main/java/ru/deelter/vrcamera/sync/plugin/PhotoList.java → plugin/src/main/java/ru/deelter/vrcamera/sync/plugin/SyncPlugin.java
- `SyncPlugin` --references--> `SheetStore`  [EXTRACTED]
  plugin/src/main/java/ru/deelter/vrcamera/sync/plugin/SyncPlugin.java → plugin/src/main/java/ru/deelter/vrcamera/sync/plugin/SheetStore.java
- `SyncPlugin` --implements--> `CameraApi`  [EXTRACTED]
  plugin/src/main/java/ru/deelter/vrcamera/sync/plugin/SyncPlugin.java → plugin/src/main/java/ru/deelter/vrcamera/sync/plugin/api/CameraApi.java
- `OutputWindow` --references--> `WindowPlace`  [EXTRACTED]
  src/client/java-26.2/ru/deelter/vrcamera/client/desktop/OutputWindow.java → src/client/java/ru/deelter/vrcamera/client/desktop/WindowPlace.java

## Import Cycles
- None detected.

## Communities (103 total, 10 thin omitted)

### Community 0 - "Protocol"
Cohesion: 0.05
Nodes (34): CustomPacketPayload, DataInputStream, DataOutputStream, FunctionalInterface, RegistryFriendlyByteBuf, Override, SyncPayload, IndexedPng (+26 more)

### Community 1 - ".init"
Cohesion: 0.05
Nodes (35): Native, Pointer, Identifier, Minecraft, NativeImage, String, PaletteSample, Button (+27 more)

### Community 2 - "RemoteCameras.java"
Cohesion: 0.05
Nodes (49): CameraWidgetRenderState, ItemStackRenderState, Matrix4f, ArrayDeque, Nullable, Quaternionf, Quaternionfc, Sample (+41 more)

### Community 3 - "DesktopGui.java"
Cohesion: 0.05
Nodes (40): AbstractWidget, GameRenderer, Gui, GuiEventListener, DesktopGui, DeltaTracker, Identifier, List (+32 more)

### Community 4 - "ChromaKey"
Cohesion: 0.06
Nodes (31): Int2LongOpenHashMap, LevelRenderer, LevelRenderState, ParticlesRenderState, ChromaKey, Boolean, Entity, String (+23 more)

### Community 5 - "PhotoStore"
Cohesion: 0.07
Nodes (26): Avatar, Class, DateTimeFormatter, FiguraAPI, FiguraVec2, FiguraVec3, FileTime, LuaWhitelist (+18 more)

### Community 6 - "Director"
Cohesion: 0.08
Nodes (16): Biome, Context, Director, Event, Entity, List, Random, String (+8 more)

### Community 7 - ".init"
Cohesion: 0.06
Nodes (25): Float, CameraApi, Nullable, Player, String, TimeUnit, Builder, CameraView (+17 more)

### Community 8 - "SyncPlugin"
Cohesion: 0.12
Nodes (15): Command, Client, ArrayDeque, Camera, CommandSender, List, Location, Long (+7 more)

### Community 9 - "CameraMixin"
Cohesion: 0.07
Nodes (27): Kept, ModifyArg, Shadow, Quaternionf, Vec3, Vector3f, Vector3fc, Kept (+19 more)

### Community 10 - "PhotoSync"
Cohesion: 0.08
Nodes (14): Integer, List, Long, Map, NativeImage, NotNull, Pose, Quaternionf (+6 more)

### Community 11 - "Vive.java"
Cohesion: 0.07
Nodes (19): DebugOverlay, GuiGraphicsExtractor, NativeImage, PixelArt, Identifier, InteractionHand, LocalPlayer, Override (+11 more)

### Community 12 - "Subject"
Cohesion: 0.12
Nodes (14): AABB, DroppedCamera, Hit, Impact, BlockHitResult, BlockPos, Entity, Quaternionf (+6 more)

### Community 13 - "SheetStore"
Cohesion: 0.09
Nodes (18): Collection, Integer, List, Logger, Long, Map, NotNull, Nullable (+10 more)

### Community 14 - ".isEmpty"
Cohesion: 0.12
Nodes (8): List, Runnable, String, FreeCamera, List, Path, Set, String

### Community 15 - "DesktopCamera.java"
Cohesion: 0.07
Nodes (17): CameraType, ScreenOutput, Blocked, ClientLevel, Entity, KeyMapping, NotNull, Nullable (+9 more)

### Community 17 - ".isCameraPicture"
Cohesion: 0.10
Nodes (22): Font, Hud, MouseHandler, Overlay, CameraHud, Component, GuiMixin, DeltaTracker (+14 more)

### Community 18 - "PhotoSheet"
Cohesion: 0.12
Nodes (14): Matrix3f, Quaternionf, BlockHitResult, BlockPos, Identifier, Level, Nullable, Quaternionf (+6 more)

### Community 19 - "CameraGrab"
Cohesion: 0.10
Nodes (15): Deque, IntFunction, IntPredicate, CameraGrab, LocalPlayer, NotNull, Pose, Quaternionf (+7 more)

### Community 20 - "CameraController"
Cohesion: 0.11
Nodes (11): Enum, ProcessType, CameraController, Component, Entity, LocalPlayer, Mode, Override (+3 more)

### Community 21 - "PhotoAlbum"
Cohesion: 0.11
Nodes (16): ArrayDeque, Boolean, Component, Consumer, Identifier, Integer, LocalPlayer, Minecraft (+8 more)

### Community 22 - "CameraConfig"
Cohesion: 0.09
Nodes (17): AimView, CameraConfig, Gson, List, Map, NotNull, Path, String (+9 more)

### Community 23 - "PhotoPinEvent"
Cohesion: 0.10
Nodes (22): Cancellable, PlayerEvent, CameraSwitchEvent, HandlerList, Location, NotNull, Nullable, Override (+14 more)

### Community 24 - "SodiumSectionManagerMixin"
Cohesion: 0.09
Nodes (23): CloudStatus, Exception, Field, FramerateThrottleReason, MappableRingBuffer, CloudSlots, Minecraft, CloudRendererMixin (+15 more)

### Community 25 - "EventHandler"
Cohesion: 0.10
Nodes (12): BlockBreakEvent, BlockBurnEvent, BlockExplodeEvent, BlockFadeEvent, BlockFromToEvent, BlockPistonExtendEvent, BlockPistonRetractEvent, EntityExplodeEvent (+4 more)

### Community 26 - "SheetReach"
Cohesion: 0.10
Nodes (17): CameraHints, Hint, isIdle(), Component, Long, Map, Nullable, String (+9 more)

### Community 27 - ".vrcamera$cutInPicture"
Cohesion: 0.10
Nodes (21): AutoCloseable, GuiRendererMixin, Mixin, Operation, RenderPass, Void, WrapOperation, GuiRendererMixin (+13 more)

### Community 28 - ".process"
Cohesion: 0.10
Nodes (11): CameraTracker, ClientDataHolderVR, ResourceKey, InteractionHand, Level, Nullable, Quaternionf, Vec3 (+3 more)

### Community 29 - "ClientMixins"
Cohesion: 0.14
Nodes (17): IMixinConfigPlugin, ClientMixins, ClassNode, IMixinInfo, List, Nullable, Override, Set (+9 more)

### Community 30 - ".filmFree"
Cohesion: 0.13
Nodes (10): Bounds, Entity, Gson, Level, NotNull, Pose, Quaternionf, Vec3 (+2 more)

### Community 31 - ".create"
Cohesion: 0.20
Nodes (12): AbstractConfigListEntry, ConfigEntryBuilder, Double, Optional, ConfigScreen, Boolean, Component, Consumer (+4 more)

### Community 32 - "VrcameraClient.java"
Cohesion: 0.13
Nodes (15): Category, ClientModInitializer, Contract, NonNull, Button, Component, KeyMapping, List (+7 more)

### Community 33 - "OutputWindow"
Cohesion: 0.10
Nodes (8): GLCapabilities, Minecraft, NotNull, Nullable, RenderTarget, OutputWindow, Native, WindowInput

### Community 34 - "Rig"
Cohesion: 0.13
Nodes (8): Smooth, SmoothAngle, NotNull, Vec3, SmoothVec, Quaternionf, Vec3, Rig

### Community 35 - ".register"
Cohesion: 0.20
Nodes (12): CommandContext, CommandDispatcher, CompletableFuture, Component, FabricClientCommandSource, LiteralArgumentBuilder, Pattern, Predicate (+4 more)

### Community 36 - ".update"
Cohesion: 0.16
Nodes (3): Hands, List, Map

### Community 37 - ".clamp"
Cohesion: 0.15
Nodes (4): CamMath, NotNull, Vec3, Override

### Community 38 - "CameraEffects"
Cohesion: 0.22
Nodes (7): CameraEffects, Entity, Level, LocalPlayer, Random, SoundEvent, Vec3

### Community 39 - "OutputWindow"
Cohesion: 0.12
Nodes (6): SDL_EventFilter, Minecraft, NotNull, Nullable, RenderTarget, OutputWindow

### Community 40 - "Box"
Cohesion: 0.23
Nodes (4): Box, Native, Native, WindowPlace

### Community 41 - "VoiceEars.java"
Cohesion: 0.14
Nodes (13): EventRegistration, Override, String, SimpleVoiceChatEars, Ears, Vec3, VoiceEars, CallbackInfo (+5 more)

### Community 42 - "CameraShutter"
Cohesion: 0.19
Nodes (8): HeldInteractModule, CameraShutter, Identifier, InteractionHand, LocalPlayer, Override, Vec3, PhotoGesture

### Community 43 - "LooseSheets"
Cohesion: 0.16
Nodes (12): Collection, Integer, List, Long, Map, NotNull, Pose, Sheet (+4 more)

### Community 44 - "Subject.java"
Cohesion: 0.14
Nodes (8): JumpSteady, Entity, Player, Set, Vec3, LocalPlayer, VRData, VrSubject

### Community 45 - "CameraPull"
Cohesion: 0.22
Nodes (7): CameraPull, Identifier, InteractionHand, LocalPlayer, Override, Vec3, PullStyle

### Community 46 - "DirectorPass.java"
Cohesion: 0.21
Nodes (8): DirectorPass, DeltaTracker, List, Minecraft, Nullable, RenderTarget, String, Vector4fc

### Community 48 - ".scale"
Cohesion: 0.22
Nodes (4): LocalPlayer, Vec3, WorldProbe, Object

### Community 49 - "DitheredBlocks"
Cohesion: 0.17
Nodes (8): BlockState, MethodHandle, DitheredBlocks, Throwable, BlockDitheringConfigMixin, Mixin, ModifyReturnValue, Pseudo

### Community 50 - "PhotoList"
Cohesion: 0.24
Nodes (8): ClickEvent, CommandSender, Component, Player, String, PhotoList, TextColor, World

### Community 51 - ".drawGuide"
Cohesion: 0.20
Nodes (9): across(), curve(), FrameGuide, frames(), next(), up(), Method, RenderTarget (+1 more)

### Community 52 - "VRCamera user guide"
Cohesion: 0.12
Nodes (16): Camera in your hands, Commands, Controls, Director by hand, Figura avatars, Headset off, VR gone, How the camera avoids blocks, How the director works (+8 more)

### Community 53 - "Справочник VRCamera"
Cohesion: 0.12
Nodes (16): Аватары Figura, Если что-то не так, Известные ограничения, Как камера избегает блоков, Как работает режиссёр, Камера в руках, Команды, Метка, значок и отладочный оверлей (+8 more)

### Community 54 - "ModePicker"
Cohesion: 0.29
Nodes (6): Button, Component, List, Mode, String, ModePicker

### Community 55 - "SyncPlugin.java"
Cohesion: 0.15
Nodes (11): BlockDestroyEvent, EntityChangeBlockEvent, JavaPlugin, Listener, PlayerChangedWorldEvent, PlayerQuitEvent, PlayerRegisterChannelEvent, CleanPicture (+3 more)

### Community 56 - ".finishPin"
Cohesion: 0.29
Nodes (4): UUID, Sound, Pin, PinResult

### Community 57 - "VRCamera"
Cohesion: 0.14
Nodes (14): Build, Camera in your hands, Cameras from a plugin, Controls, Figura avatars, Install, Known limits, Publishing (+6 more)

### Community 58 - "AbstractTexture"
Cohesion: 0.21
Nodes (7): AbstractTexture, Override, RenderTarget, TargetTexture, Override, RenderTarget, TargetTexture

### Community 59 - "VRPlayerModelMixin.java"
Cohesion: 0.26
Nodes (9): AvatarRenderState, HumanoidArm, PlayerModel, CallbackInfo, Inject, Mixin, Pseudo, Vector3f (+1 more)

### Community 60 - ".add"
Cohesion: 0.32
Nodes (5): OnPress, CameraMenuScreen, Button, Component, Override

### Community 63 - ".lines"
Cohesion: 0.17
Nodes (3): CameraDebug, List, String

### Community 64 - ".settings"
Cohesion: 0.23
Nodes (6): ConfigScreenFactory, ModMenuApi, ClothConfig, Screen, Override, ModMenuIntegration

### Community 65 - "Settings"
Cohesion: 0.17
Nodes (12): Collision, Director, Free cameras, General, Motion, PC, Per shot, Photos (+4 more)

### Community 66 - "Настройки"
Cohesion: 0.17
Nodes (12): VR, Движение, Коллизии, Настройки, Общее, ПК, Поля плана, Режиссёр (+4 more)

### Community 67 - "VRCamera"
Cohesion: 0.17
Nodes (12): API плагина для серверов, VRCamera, Быстрый старт, Известные ограничения, Камера в руках, Настройка Vivecraft и OBS, Настройки и помощь, Особая благодарность (+4 more)

### Community 68 - "PhotoPreview.java"
Cohesion: 0.31
Nodes (4): GuiGraphicsExtractor, Minecraft, Nullable, PhotoPreview

### Community 69 - "Picture"
Cohesion: 0.29
Nodes (4): BufferedImage, NotNull, PhotoCodec, Picture

### Community 70 - ".accept"
Cohesion: 0.38
Nodes (7): Consumer, Function, FlawlessFrames, Boolean, List, Override, String

### Community 71 - "SecondButton"
Cohesion: 0.42
Nodes (6): ControllerType, MCOpenVR, Method, Set, SecondButton, VRInputAction

### Community 72 - "Publishing VRCamera to CurseForge"
Cohesion: 0.24
Nodes (5): Failures and retries, One-time repository setup, Preview without publishing, Publish a real release later, Publishing VRCamera to CurseForge

### Community 73 - ".width"
Cohesion: 0.27
Nodes (3): Hole, String, SeeThrough

### Community 74 - ".render"
Cohesion: 0.20
Nodes (5): Level, Pose, PoseStack, SubmitNodeCollector, VertexConsumer

### Community 75 - "HandStabilizer"
Cohesion: 0.36
Nodes (4): HandStabilizer, Quaternionf, Quaternionfc, Vec3

### Community 77 - "GameFrame"
Cohesion: 0.32
Nodes (3): GameFrame, DeltaTracker, Minecraft

### Community 78 - "GameFrame"
Cohesion: 0.32
Nodes (3): GameFrame, DeltaTracker, Minecraft

### Community 79 - ".steady"
Cohesion: 0.39
Nodes (5): LocalPlayer, Minecraft, UnaryOperator, Vec3, ViewBob

### Community 80 - ".update"
Cohesion: 0.43
Nodes (3): Vec3, VRData, LimbStrikes

### Community 81 - "SodiumCameraTimingMixin.java"
Cohesion: 0.39
Nodes (6): Boolean, CallbackInfoReturnable, Inject, Mixin, Pseudo, SodiumCameraTimingMixin

### Community 82 - ".vrcamera$blowSheetsAway"
Cohesion: 0.48
Nodes (5): ClientboundExplodePacket, ClientPacketListenerMixin, CallbackInfo, Inject, Mixin

### Community 83 - "KeyboardInputMixin.java"
Cohesion: 0.48
Nodes (5): ClientInput, CallbackInfo, Inject, Mixin, KeyboardInputMixin

### Community 85 - ".draw"
Cohesion: 0.43
Nodes (4): CameraIndicator, String, UnaryOperator, Vec3

### Community 86 - "SkyRendererAccessor.java"
Cohesion: 0.48
Nodes (5): Accessor, Mixin, Mutable, RenderTarget, SkyRendererAccessor

### Community 87 - "MobAccessor.java"
Cohesion: 0.53
Nodes (4): Invoker, Mixin, SoundEvent, MobAccessor

### Community 89 - "EntityMixin.java"
Cohesion: 0.53
Nodes (4): EntityMixin, CallbackInfo, Inject, Mixin

### Community 90 - "Vrcamera.java"
Cohesion: 0.47
Nodes (3): Logger, String, Vrcamera

### Community 91 - "release_plan.py"
Cohesion: 0.60
Nodes (4): main(), plan(), properties(), Validate release input without interpolating release text into shell commands.

### Community 93 - "VrCommands.java"
Cohesion: 0.40
Nodes (3): FabricClientCommandSource, LiteralArgumentBuilder, VrCommands

### Community 94 - "Photos"
Cohesion: 0.50
Nodes (4): Photos, Pictures from the internet, Sharing photos on a server, Sheets

### Community 95 - "Фото"
Cohesion: 0.50
Nodes (4): Картинки из интернета, Листки, Общие фото на сервере, Фото

## Knowledge Gaps
- **84 isolated node(s):** `Mode`, `Mode`, `Install`, `Quick start`, `Vivecraft and OBS setup` (+79 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **10 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `DesktopCamera` connect `DesktopCamera` to `Rig`, `PhotoStore`, `.clamp`, `Director`, `.init`, `PhotoSync`, `Subject`, `.isEmpty`, `DesktopCamera.java`, `.reach`, `DirectorPass.java`, `CameraGrab`, `CameraConfig`, `.showCamera`, `.filmFree`?**
  _High betweenness centrality (0.115) - this node is a cross-community bridge._
- **Why does `CameraConfig` connect `CameraConfig` to `Rig`, `DesktopGui.java`, `.clamp`, `Director`, `Box`, `CameraShutter`, `Subject.java`, `CameraPull`, `Subject`, `DesktopCamera.java`, `DesktopCamera`, `.reach`, `.scale`, `CameraGrab`, `CameraController`, `.filmFree`, `.create`?**
  _High betweenness centrality (0.063) - this node is a cross-community bridge._
- **Why does `CameraController` connect `CameraController` to `VrcameraClient.java`, `Rig`, `.clamp`, `Director`, `SecondButton`, `CameraShutter`, `HandStabilizer`, `Subject`, `CameraPull`, `.add`, `Vive.java`, `.update`, `CameraGrab`, `CameraConfig`, `VRPlayerModelMixin.java`, `.process`, `.lines`?**
  _High betweenness centrality (0.060) - this node is a cross-community bridge._
- **What connects `Validate release input without interpolating release text into shell commands.`, `Mode`, `Mode` to the rest of the system?**
  _85 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Protocol` be split into smaller, more focused modules?**
  _Cohesion score 0.052795031055900624 - nodes in this community are weakly interconnected._
- **Should `.init` be split into smaller, more focused modules?**
  _Cohesion score 0.053482221569203646 - nodes in this community are weakly interconnected._
- **Should `RemoteCameras.java` be split into smaller, more focused modules?**
  _Cohesion score 0.0519311911716975 - nodes in this community are weakly interconnected._