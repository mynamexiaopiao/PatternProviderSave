package com.xiaopiao.patternprovidersave.mixin.ae2;

import appeng.api.stacks.GenericStack;
import appeng.helpers.patternprovider.PatternProviderLogic;
import appeng.helpers.patternprovider.PatternProviderLogicHost;
import appeng.helpers.patternprovider.PatternProviderReturnInventory;
import appeng.util.inv.AppEngInternalInventory;
import com.xiaopiao.patternprovidersave.IsDrop;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;

@Mixin(PatternProviderLogic.class)
public class PatternProviderLogicMixin implements IsDrop {

    boolean isDrop = true;

    @Shadow @Final private List<GenericStack> sendList;

    @Shadow @Final private PatternProviderLogicHost host;

    @Shadow @Final private PatternProviderReturnInventory returnInv;


    @Shadow
    @Final
    private AppEngInternalInventory patternInventory;

    /**
     * @author
     * @reason
     */
    @Overwrite(remap = false)
    public void addDrops(List<ItemStack> drops) {
        if (isDrop){
            for(ItemStack stack : this.patternInventory) {
                drops.add(stack);
            }
        }


        for(GenericStack stack : this.sendList) {
            stack.what().addDrops(stack.amount(), drops, this.host.getBlockEntity().getLevel(), this.host.getBlockEntity().getBlockPos());
        }



        this.returnInv.addDrops(drops, this.host.getBlockEntity().getLevel(), this.host.getBlockEntity().getBlockPos());
    }






    public void clearReturnAndList(){
        sendList.clear();
        returnInv.clear();
    }

    @Override
    public boolean getIsDrop() {
        return isDrop;
    }

    @Override
    public void setIsDrop(boolean isDrop) {
        this.isDrop = isDrop;
    }
}
