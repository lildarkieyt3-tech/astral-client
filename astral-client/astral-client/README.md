# Astral Client

A lightweight client-side Fabric mod for Minecraft 1.21.11.

## Features

| Feature | Default key | Notes |
|---|---|---|
| Zoom | `C` (hold) | Smooth zoom in/out |
| Fullbright | `B` | Toggle; gamma is restored on exit |
| Toggle Sprint | `V` | Auto-sprints while holding forward |
| HUD | `H` | FPS, XYZ, facing, CPS, active toggles |

All keys can be rebound under **Options → Controls → Key Binds → Astral Client**.

## Building

Requires JDK 21. Uses Mojang official mappings (Yarn ends at 1.21.11).

```
./gradlew build
```

The jar is written to `build/libs/astral-client-1.0.0.jar`. Drop it into your
`mods` folder together with Fabric Loader and Fabric API.

If the project has no Gradle wrapper yet, run `gradle wrapper`
once (or generate the project from https://fabricmc.net/develop).
