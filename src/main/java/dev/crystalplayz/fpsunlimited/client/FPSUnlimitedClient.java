package dev.crystalplayz.fpsunlimited.client;

import java.util.Arrays;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;

import dev.crystalplayz.fpsunlimited.FPSUnlimited;

/**
 * Optional, low-overhead client tick profiler.
 *
 * Enable with -Dfps_unlimited.profiler=true in the Java arguments.
 * It is disabled by default and does not change game behavior.
 */
public final class FPSUnlimitedClient implements ClientModInitializer {
    private static final boolean PROFILER_ENABLED =
            Boolean.getBoolean("fps_unlimited.profiler");

    @Override
    public void onInitializeClient() {
        if (!PROFILER_ENABLED) {
            return;
        }

        ClientTickEvents.START_CLIENT_TICK.register(TickProfiler::begin);
        ClientTickEvents.END_CLIENT_TICK.register(TickProfiler::end);
        FPSUnlimited.LOGGER.info("FPS Unlimited tick profiler enabled (200-tick reports).");
    }

    private static final class TickProfiler {
        private static final int WINDOW_SIZE = 200;
        private static final long[] SAMPLES = new long[WINDOW_SIZE];
        private static int sampleCount;
        private static int nextSample;
        private static long tickStartNanos;

        private static void begin(Minecraft client) {
            tickStartNanos = System.nanoTime();
        }

        private static void end(Minecraft client) {
            long elapsed = System.nanoTime() - tickStartNanos;
            if (elapsed < 0L) {
                return;
            }

            SAMPLES[nextSample] = elapsed;
            nextSample = (nextSample + 1) % WINDOW_SIZE;

            if (sampleCount < WINDOW_SIZE) {
                sampleCount++;
            }

            if (sampleCount == WINDOW_SIZE && nextSample == 0) {
                report();
            }
        }

        private static void report() {
            long[] sorted = SAMPLES.clone();
            Arrays.sort(sorted);

            long total = 0L;
            for (long sample : SAMPLES) {
                total += sample;
            }

            double averageMs = total / (double) WINDOW_SIZE / 1_000_000.0;
            double p95Ms = sorted[(int) Math.ceil(WINDOW_SIZE * 0.95) - 1]
                    / 1_000_000.0;
            double maxMs = sorted[WINDOW_SIZE - 1] / 1_000_000.0;

            FPSUnlimited.LOGGER.info(
                    "Client tick profile (last {} ticks): avg={} ms, p95={} ms, max={} ms",
                    WINDOW_SIZE,
                    String.format(java.util.Locale.ROOT, "%.2f", averageMs),
                    String.format(java.util.Locale.ROOT, "%.2f", p95Ms),
                    String.format(java.util.Locale.ROOT, "%.2f", maxMs)
            );
        }
    }
}
