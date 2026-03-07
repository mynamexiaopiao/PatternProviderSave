package com.xiaopiao.patternprovidersave.mixin.ae2;

import appeng.api.inventories.InternalInventory;
import appeng.blockentity.crafting.PatternProviderBlockEntity;
import appeng.blockentity.grid.AENetworkBlockEntity;
import appeng.helpers.patternprovider.PatternProviderLogic;
import appeng.helpers.patternprovider.PatternProviderLogicHost;
import appeng.util.SettingsFrom;
import com.xiaopiao.patternprovidersave.IsDrop;
import com.xiaopiao.patternprovidersave.util.ModHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;


@Mixin(PatternProviderBlockEntity.class)
public abstract class PatternProviderBlockEntityMixin extends AENetworkBlockEntity implements PatternProviderLogicHost {

    @Shadow
    public abstract PatternProviderLogic getLogic();

    public PatternProviderBlockEntityMixin(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    @Inject(method = "saveAdditional" , at = @At("RETURN") ,remap = true)
    private void injectSaveAdditional(CompoundTag data, CallbackInfo ci){
        InternalInventory patternInv = this.getLogic().getPatternInv();
        NonNullList<ItemStack> stacks = NonNullList.create();
        patternInv.forEach(stacks::add);
        ContainerHelper.saveAllItems(data ,stacks);

        data.putInt("slotCount" , patternInv.size());
    }

    @Inject(method = "addAdditionalDrops" , at = @At("HEAD") , remap = false)
    private void injectAddAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops, CallbackInfo ci){
        if (ModHelper.isXMod(this.getBlockState().getBlock())){
            PatternProviderLogic logic = this.getLogic();
            if (logic instanceof IsDrop isDrop){
                isDrop.setIsDrop(false);
            }
        }
    }





}
