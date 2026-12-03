# U-Team-Core 5.6.2.384 (Fabric, Minecraft 1.21.1) – mixin fix

Unofficial patched build of [U-Team-Core](https://github.com/MC-U-Team/U-Team-Core) by Team UTeam (HyCraftHD, MrTroble), licensed under the Apache License 2.0 (see `LICENSE`).

Jar: `releases/u_team_core-fabric-1.21.1-5.6.2.384-mixinfix.jar`

## Problem

On a dedicated server the original jar logs this error at startup:

```
uteamcore.mixins.json:UContainerMenuScreenMixin from mod uteamcore: Super class 'net.minecraft.class_465' of UContainerMenuScreenMixin was not found in the hierarchy of target class 'info/u_team/u_team_core/screen/UContainerMenuScreen'
```

`uteamcore.mixins.json` lists client-only mixins in the common `mixins` section, so the server tries to load them, but the client class `AbstractContainerScreen` (`class_465`) does not exist there.

## Changes compared to the original `u_team_core-fabric-1.21.1-5.6.2.384.jar`

1. `uteamcore.mixins.json`: moved the client-only mixins `ClientPacketListenerMixin`, `MinecraftMixin`, `KeyboardHandlerMixin` and `UContainerMenuScreenMixin` from `mixins` to a new `client` section. All other mixins are unchanged.
2. Removed the jar signature (`META-INF/HYCRAFTH.SF`, `META-INF/HYCRAFTH.RSA`), because it no longer matches the modified file.

All classes and other resources are byte-identical to the original jar. Neither U-Team-Core nor Fabric Loader checks the signature.

## Usage

Replace `u_team_core-fabric-1.21.1-5.6.2.384.jar` with this jar on the server. Clients can use it too, it behaves the same there.
