# Pory Client — Minecraft Java 1.21.11

A client-side Fabric mod with a Meteor-inspired dark Click GUI and a lightweight HUD.
This is an independent project; it does not include or modify Meteor Client.

## Included

- Right Shift opens the Click GUI.
- Click modules to toggle them.
- Custom HUD with Pory branding.
- Coordinates (XYZ).
- FPS and server ping.
- WASD keystrokes.
- Armor durability readout.

All included features are client-side display/customization features. No combat or movement automation is included.

## Toolchain

- Minecraft Java Edition 1.21.11
- Java 21
- Fabric Loader 0.18.4
- Fabric API 0.141.7+1.21.11
- Yarn mappings 1.21.11+build.4
- Fabric Loom 1.14-SNAPSHOT

## Build

1. Install a Java 21 JDK and Gradle 8.14 or newer.
2. Open this folder in IntelliJ IDEA (recommended) or run `gradle build`.
3. The output JAR will be in `build/libs/`.

The first build needs an internet connection so Gradle can download Minecraft and Fabric dependencies.

## Add to Lunar Client

Lunar's official guide says custom Fabric mods can be added through the Fabric add-on on supported Minecraft versions. In the Lunar launcher:

1. Select Minecraft 1.21.11 and the Fabric add-on.
2. Open that profile's settings and choose **Mods**.
3. Drag the built `pory-client-1.0.0.jar` into the mods window.
4. Launch the profile.

Lunar notes that not every Fabric mod is guaranteed to work with Lunar. This project is designed as a small client-only Fabric mod, but compatibility must still be tested in your exact Lunar profile.

## Controls

- **Right Shift** — open Pory Click GUI
- **Escape** — close the GUI
- Click a module row — toggle that HUD element

## Notes

This is source code, not a precompiled JAR. I cannot verify a successful Gradle build or a Lunar launch from this environment. If the build reports a mapping/API mismatch, share the full error output and it can be corrected.
