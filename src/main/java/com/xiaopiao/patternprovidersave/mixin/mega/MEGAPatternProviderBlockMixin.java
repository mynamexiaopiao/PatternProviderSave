package com.xiaopiao.patternprovidersave.mixin.mega;

import appeng.block.AEBaseEntityBlock;
import appeng.blockentity.crafting.PatternProviderBlockEntity;
import appeng.core.definitions.AEBlockEntities;
import appeng.items.tools.quartz.QuartzWrenchItem;
import com.xiaopiao.patternprovidersave.util.Helper;
import com.xiaopiao.patternprovidersave.util.SaveHandler;
import gripe._90.megacells.block.MEGAPatternProviderBlock;
import gripe._90.megacells.block.entity.MEGAPatternProviderBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

import java.util.List;

@Mixin (MEGAPatternProviderBlock.class)
public abstract class MEGAPatternProviderBlockMixin extends AEBaseEntityBlock<MEGAPatternProviderBlockEntity> {


    public MEGAPatternProviderBlockMixin(Properties props) {
        super(props);
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState state1, boolean is) {
        super.onPlace( state,level,pos,state1,is);

        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (blockEntity instanceof PatternProviderBlockEntity p){
            Helper.clearReturnAndList(p.getLogic());
        }
    }


    @Override
    public void playerWillDestroy(Level level, BlockPos pos, BlockState blockState, Player player) {
        BlockEntity blockentity = level.getBlockEntity(pos);
        if (blockentity instanceof PatternProviderBlockEntity patternProviderBlockEntity
                && player.isCreative()
                && !(player.getMainHandItem().getItem() instanceof QuartzWrenchItem)) {
            ItemStack itemstack = new ItemStack(this);
            if (!patternProviderBlockEntity.getLogic().getPatternInv().isEmpty()) {
                blockentity.saveToItem(itemstack);
            }
            if (patternProviderBlockEntity.hasCustomName()){
                itemstack.setHoverName(patternProviderBlockEntity.getCustomName());
            }
            ItemEntity itementity = new ItemEntity(level, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, itemstack);
            itementity.setDefaultPickUpDelay();
            level.addFreshEntity(itementity);
        }
        super.playerWillDestroy(level, pos, blockState, player);
    }

    @Override
    public @NotNull List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        super.getDrops(state, builder);
        List<ItemStack> drops = super.getDrops(state, builder);
        BlockEntity blockentity = builder.getOptionalParameter(LootContextParams.BLOCK_ENTITY);
        if (blockentity instanceof PatternProviderBlockEntity patternProviderBlockEntity) {
            for (ItemStack drop : drops) {
                if (drop.getItem() instanceof BlockItem) {
                    if (!patternProviderBlockEntity.getLogic().getPatternInv().isEmpty()) {
                        patternProviderBlockEntity.saveToItem(drop);
                    }
                    break;
                }
            }
        }
        return drops;
    }

    @Override
    public ItemStack getCloneItemStack(BlockState state, HitResult target, BlockGetter level, BlockPos pos, Player player) {
        ItemStack itemstack = super.getCloneItemStack(level, pos, state);
        level.getBlockEntity(pos, AEBlockEntities.PATTERN_PROVIDER).ifPresent((patternProviderBlockEntity) -> {
            patternProviderBlockEntity.saveToItem(itemstack);
        });
        return super.getCloneItemStack(state, target, level, pos, player);
    }
}
