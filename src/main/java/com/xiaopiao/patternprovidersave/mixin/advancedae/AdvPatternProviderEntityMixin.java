package com.xiaopiao.patternprovidersave.mixin.advancedae;

import appeng.api.inventories.InternalInventory;
import appeng.blockentity.grid.AENetworkBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.pedroksl.advanced_ae.common.blocks.AdvPatternProviderBlock;
import net.pedroksl.advanced_ae.common.entities.AdvPatternProviderEntity;
import net.pedroksl.advanced_ae.common.logic.AdvPatternProviderLogicHost;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(AdvPatternProviderEntity.class)
public abstract class AdvPatternProviderEntityMixin extends AENetworkBlockEntity implements AdvPatternProviderLogicHost {
    public AdvPatternProviderEntityMixin(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    @Inject(method = "saveAdditional" , at = @At("RETURN") ,remap = true)
    private void injectSaveAdditional(CompoundTag data, CallbackInfo ci){
        InternalInventory patternInv = this.getLogic().getPatternInv();
        NonNullList<ItemStack> stacks = NonNullList.create();
        patternInv.forEach(stacks::add);
        ContainerHelper.saveAllItems(data ,stacks);
    }




}
