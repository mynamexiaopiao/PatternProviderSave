package com.xiaopiao.patternprovidersave.mixin.mega;

import com.xiaopiao.patternprovidersave.util.SaveHandler;
import gripe._90.megacells.block.MEGAPatternProviderBlockItem;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(MEGAPatternProviderBlockItem.class)
public class MEGAPatternProviderBlockItemMixin {
    @Inject(method = "addCheckedInformation" ,at = @At("TAIL"), remap = false )
    public void a(ItemStack stack, Level level, List<Component> lines, TooltipFlag flag, CallbackInfo ci){
        SaveHandler.blockTooltipTool(stack, lines);
    }
}
