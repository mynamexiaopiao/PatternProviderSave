package com.xiaopiao.patternprovidersave.mixin.ae2;

import appeng.api.inventories.InternalInventory;
import appeng.api.parts.IPartItem;
import appeng.blockentity.crafting.PatternProviderBlockEntity;
import appeng.helpers.patternprovider.PatternProviderLogic;
import appeng.helpers.patternprovider.PatternProviderLogicHost;
import appeng.parts.AEBasePart;
import appeng.parts.crafting.PatternProviderPart;
import appeng.util.SettingsFrom;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(PatternProviderPart.class)
public abstract class PatternProviderPartMixin extends AEBasePart implements PatternProviderLogicHost {

    public PatternProviderPartMixin(IPartItem<?> partItem) {
        super(partItem);
    }

    @Inject(method = "exportSettings" , at = @At("HEAD") ,remap = false)
    private void injectSaveAdditional(SettingsFrom mode, CompoundTag data, CallbackInfo ci){
        InternalInventory patternInv = this.getLogic().getPatternInv();

        if (!patternInv.isEmpty()){
            NonNullList<ItemStack> stacks = NonNullList.create();
            patternInv.forEach(stacks::add);
            ContainerHelper.saveAllItems(data ,stacks);

            data.putInt("slotCount" , patternInv.size());
        }
    }

    @Inject(method = "importSettings" , at = @At("HEAD") ,remap = false)
    private void injectReadFromNbt(SettingsFrom mode, CompoundTag data, Player player, CallbackInfo ci){
        if (data.contains("Items")) {
            NonNullList<ItemStack> stacks = NonNullList.withSize(this.getLogic().getPatternInv().size(), ItemStack.EMPTY);
            ContainerHelper.loadAllItems(data, stacks);
            InternalInventory patternInv = this.getLogic().getPatternInv();
            for (int i = 0; i < stacks.size(); i++) {
                patternInv.setItemDirect(i, stacks.get(i));
            }
        }
    }


    @Override
    public void addPartDrop(List<ItemStack> drops, boolean wrenched) {
        ItemStack stack = new ItemStack(this.getPartItem());
        CompoundTag tag = new CompoundTag();
        BlockEntity blockEntity = this.getBlockEntity();
        if (!this.getLogic().getPatternInv().isEmpty()) {
            blockEntity.saveToItem(stack);
        }
        this.exportSettings(SettingsFrom.DISMANTLE_ITEM, tag);
        if (!tag.isEmpty()) {
            stack.setTag(tag);
        }
        drops.add(stack);
    }


}
