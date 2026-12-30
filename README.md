# Packed Worldgen

A data-driven Minecraft Java world-generation mod for Minecraft 26.3.

## Features

- Extremely frequent vanilla ore generation across the Overworld and Nether.
- Much larger vanilla ore veins, with exposed ore generation enabled.
- Covers coal, iron, copper, gold, redstone, lapis, diamond, emerald, Nether gold, Nether quartz, and ancient debris.
- Villages generate much closer together than in vanilla.
- Toolsmith buildings receive a very large weight in all five vanilla village styles.
- Toolsmith chests contain many more rolls and substantially larger resource stacks.

## Requirements

- Minecraft Java Edition 26.3
- Fabric Loader 0.19.5+
- Java 25

This is a data-driven Fabric mod. It does not add Iron Man content, FPS tweaks, custom ores, or custom blocks.

## Notes

World-generation changes apply to newly generated chunks and newly generated villages. Existing explored terrain and already-generated villages are not retroactively changed.

Village pieces are selected by Minecraft's jigsaw pool system, so heavily weighting toolsmith buildings makes them common but cannot guarantee an exact building count in every individual village.
