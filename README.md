# Dragon Souls

A Minecraft Java Edition mod for Forge 1.20.1 (47.x), built with Java 17.

## Current development build

The first playable creature is the **Golden Dragon**.

Implemented in source:
- A custom hostile Golden Dragon entity with a large 3D model and animated wings and tail.
- Basic hostile AI: detects and pursues players, attacks at close range, and can be damaged.
- A Golden Dragon Spawn Egg in the Spawn Eggs creative tab.
- When the dragon is defeated, it is replaced by a hovering Golden Dragon Spirit.
- Right-click the spirit while holding the Soul Extractor to receive a Golden Dragon Soul.
- Soul Extractor and Golden Dragon Soul have custom pixel-art textures.

## Testing in Minecraft

1. Install Minecraft Java 1.20.1 with Forge 47.x and Java 17.
2. Put the built `dragonsouls-0.1.0.jar` in the instance's `mods` folder.
3. Launch a world in Creative mode.
4. Find **Golden Dragon Spawn Egg** in the Spawn Eggs tab, or run:

```mcfunction
/summon dragonsouls:golden_dragon
```

5. Fight the dragon. When it is defeated, its spirit should appear.
6. Hold **Soul Extractor** and right-click the spirit to collect **Golden Dragon Soul**.

## Not implemented yet

- Natural world spawning and custom biome/structure generation.
- Flight navigation and ranged breath attacks.
- Golden Dragon's unique weapon and special abilities.
- Cinematic finishing camera.
- Shadow, Frost, Inferno, Nature, Cosmic and God Dragons.

This project is being built incrementally. A successful CI build confirms compilation, not a full in-game playtest.
