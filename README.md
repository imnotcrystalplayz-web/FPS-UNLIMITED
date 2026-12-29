# FPS Unlimited

A Minecraft Java performance mod focused on maximizing FPS while preserving the vanilla experience.

## Initial target

- Minecraft Java Edition 26.3
- Fabric Loader 0.19.5+
- Fabric API 0.170.0+26.3
- Java 25
- Vanilla visuals and gameplay preserved

## Optimization priorities

FPS Unlimited targets the highest-value areas first:

1. Chunk and terrain rendering overhead.
2. Block-entity render-data preparation.
3. Entity render submission overhead without hiding entities.
4. Repeated lighting and render-state calculations where results can be safely reused.
5. Temporary allocations that cause garbage-collection stutters.
6. Background work scheduling and frame-time consistency.

## Design rules

- Never hide entities or blocks to gain FPS.
- Never reduce texture, lighting, shadow, or animation quality.
- Never alter world generation or gameplay.
- Avoid duplicate caches and competing worker pools.
- Keep each optimization isolated so it can be benchmarked and disabled independently.
- Keep a change only when repeated tests show a real improvement.

## Current implementation

The first performance integration uses Fabric API 0.170.0+26.3. Its 26.3 release line includes an optimization that collects block-entity render data once per chunk, reducing repeated preparation work. FPS Unlimited will build its own targeted optimizations on top of this supported rendering foundation.

This is an integration step, not a claim of a measured FPS increase. FPS gains will only be reported after repeatable vanilla-versus-mod benchmarks.

## Development principles

- Measure against an unmodified vanilla baseline.
- Prefer exact-output optimizations.
- Test on the target Minecraft version before adding more complex renderer changes.
- Support additional Minecraft versions and mod loaders only after the first target is stable.
