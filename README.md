# COOKIE CLIENT

Fabric client-side visual/HUD mod for Minecraft 1.21.11 (Java 21).

## Included
- Right Shift: open/close ClickGUI
- H: toggle HUD
- B: toggle Fullbright
- HUD: client label, FPS, coordinates
- ClickGUI toggles HUD, coordinates and Fullbright
- GitHub Actions workflow builds the JAR automatically

This starter intentionally focuses on fair-play visual and HUD features. It does not include player/base tracking, x-ray, or server-rule bypasses.

## Build
Install JDK 21 and Gradle, then run:

```bash
gradle build
```

The mod JAR will be in `build/libs/`.

## GitHub build
Push this folder to a GitHub repository. Open **Actions**, run or wait for **Build COOKIE CLIENT**, then download the `cookie-client-1.21.11` artifact from the completed workflow.
