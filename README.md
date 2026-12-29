# FPS Unlimited

A Minecraft Java performance mod focused on maximizing FPS while preserving the vanilla experience.

## Initial target

- Minecraft Java Edition 26.3
- Fabric
- Vanilla visuals and gameplay preserved

## Design goals

FPS Unlimited focuses on reducing avoidable overhead in rendering, chunk work, entity and block-entity rendering, memory allocation, lighting calculations, GPU submissions, and background task scheduling.

It must not improve performance by hiding entities, reducing visual quality, changing textures, disabling animations, or altering gameplay.

## Development principles

- Measure performance against an unmodified vanilla baseline.
- Prefer optimizations that preserve the exact rendered result.
- Keep optimizations independently testable and easy to disable when needed.
- Support additional Minecraft versions and mod loaders only after the first target is stable.

## Status

Project foundation is being prepared. No performance claims are made until repeatable benchmarks are available.
