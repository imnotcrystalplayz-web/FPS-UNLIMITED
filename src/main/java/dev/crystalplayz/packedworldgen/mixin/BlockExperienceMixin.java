package dev.crystalplayz.packedworldgen.mixin;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Block.class)
public abstract class BlockExperienceMixin {
    private static final int PACKED_WORLDGEN_MAX_ORB_VALUE = 2477;
    private static final int PACKED_WORLDGEN_ORB_COUNT = 25;

    @ModifyVariable(method = "popExperience", at = @At("HEAD"), argsOnly = true)
    private int packedworldgen$boostOreExperience(int originalAmount) {
        ResourceLocation id = BuiltInRegistries.BLOCK.getKey((Block) (Object) this);
        String path = id.getPath();

        boolean isExperienceOre = switch (path) {
            case "coal_ore",
                 "deepslate_coal_ore",
                 "diamond_ore",
                 "deepslate_diamond_ore",
                 "emerald_ore",
                 "deepslate_emerald_ore",
                 "lapis_ore",
                 "deepslate_lapis_ore",
                 "redstone_ore",
                 "deepslate_redstone_ore",
                 "nether_quartz_ore",
                 "nether_gold_ore" -> true;
            default -> false;
        };

        return isExperienceOre
                ? PACKED_WORLDGEN_MAX_ORB_VALUE * PACKED_WORLDGEN_ORB_COUNT
                : originalAmount;
    }
}
