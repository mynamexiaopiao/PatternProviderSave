package com.xiaopiao.patternprovidersave.mixin.ae2;

import appeng.api.stacks.GenericStack;
import appeng.helpers.patternprovider.PatternProviderLogic;
import appeng.helpers.patternprovider.PatternProviderLogicHost;
import appeng.helpers.patternprovider.PatternProviderReturnInventory;
import appeng.util.inv.AppEngInternalInventory;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;

@Mixin(PatternProviderLogic.class)
public class PatternProviderLogicMixin {

    @Shadow @Final private List<GenericStack> sendList;

    @Shadow @Final private PatternProviderLogicHost host;

    @Shadow @Final private PatternProviderReturnInventory returnInv;


    /**
     * @author
     * @reason
     */
    @Overwrite(remap = false)
    public void addDrops(List<ItemStack> drops) {


        for(GenericStack stack : this.sendList) {
            stack.what().addDrops(stack.amount(), drops, this.host.getBlockEntity().getLevel(), this.host.getBlockEntity().getBlockPos());
        }

        this.returnInv.addDrops(drops, this.host.getBlockEntity().getLevel(), this.host.getBlockEntity().getBlockPos());
    }

    public void clearReturnAndList(){
        sendList.clear();
        returnInv.clear();
    }
}
