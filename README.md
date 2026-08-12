# OMB — OpenMotionBlur

Adds smooth post-processing motion blur to the game, configurable in real time.

## Features
- Post-processing motion blur (vanilla frame graph, no OptiFine/Sodium renderer needed)
- Configure from the Mod Menu (Blur amount 0–100 slider) or in-game with `/motionblur`
- Config file: `config/openmotionblur.json`
- Works with the **Vulkan renderer** (VulkanMod) and the vanilla renderer
- Supported versions: 1.21.11, 26.1, 26.1.1, 26.1.2, 26.2

## Usage
Open the pause menu → Mods → OMB → Configure, or use the `/motionblur` command.

## Requirements
- Fabric API (required)
- Mod Menu (optional — only needed for the configuration screen)

## Building
```
powershell -ExecutionPolicy Bypass -File .\build-all.ps1
```
Builds all 5 supported versions and copies the jars to `dist\<minecraft_version>\`.

## License
All Rights Reserved.
