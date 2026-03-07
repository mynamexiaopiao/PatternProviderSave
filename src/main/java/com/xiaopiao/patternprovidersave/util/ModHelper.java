package com.xiaopiao.patternprovidersave.util;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;

public class ModHelper {

   private static final List<String> mods = List.of(
            "megacells",
            "expatternprovider",
            "advanced_ae",
            "ae2"
            );

    public static boolean isXMod(Block block){
        ResourceLocation registryName = ForgeRegistries.BLOCKS.getKey(block);
        if (registryName != null) {
            String modId = registryName.getNamespace();
            for (String mod : mods) {
                if (modId.equals(mod)) {
                    return true;
                }
            }
        }
        return false;
    }
}
