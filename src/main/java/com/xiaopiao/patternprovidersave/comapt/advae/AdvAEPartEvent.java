package com.xiaopiao.patternprovidersave.comapt.advae;

import appeng.api.parts.IPart;
import appeng.api.parts.PartHelper;
import appeng.parts.crafting.PatternProviderPart;
import appeng.util.SettingsFrom;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.pedroksl.advanced_ae.common.parts.AdvPatternProviderPart;
import net.pedroksl.advanced_ae.common.parts.SmallAdvPatternProviderPart;

@Mod.EventBusSubscriber
public class AdvAEPartEvent {
    @SubscribeEvent
    public static void des(BlockEvent.BreakEvent event){

        if (!ModList.get().isLoaded("advanced_ae")){
            return;
        }

        Player player = event.getPlayer();
        Level level = player.level();
        BlockPos pos = event.getPos();

        if (!event.getPlayer().isCreative()) return;

        for (Direction direction : Direction.values()) {
            IPart part = PartHelper.getPart(level, pos, direction);
            if (part != null) {
                if (player.isCreative()) {
                    ItemStack itemstack = new ItemStack(part.getPartItem());
                    if (part instanceof SmallAdvPatternProviderPart providerPart) {
                        if (!providerPart.getLogic().getPatternInv().isEmpty()) {
                            BlockEntity blockEntity = providerPart.getBlockEntity();
                            blockEntity.saveToItem(itemstack);
                        }
                        CompoundTag tag = new CompoundTag();
                        providerPart.exportSettings(SettingsFrom.DISMANTLE_ITEM, tag);
                        if (!tag.isEmpty()) {
                            itemstack.setTag(tag);
                        }
                        ItemEntity itementity = new ItemEntity(level, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, itemstack);
                        itementity.setDefaultPickUpDelay();
                        level.addFreshEntity(itementity);
                    }else if (part instanceof AdvPatternProviderPart providerPart){
                        if (!providerPart.getLogic().getPatternInv().isEmpty()) {
                            BlockEntity blockEntity = providerPart.getBlockEntity();
                            blockEntity.saveToItem(itemstack);
                        }
                        CompoundTag tag = new CompoundTag();
                        providerPart.exportSettings(SettingsFrom.DISMANTLE_ITEM, tag);
                        if (!tag.isEmpty()) {
                            itemstack.setTag(tag);
                        }
                        ItemEntity itementity = new ItemEntity(level, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, itemstack);
                        itementity.setDefaultPickUpDelay();
                        level.addFreshEntity(itementity);
                    }

                }
            }
        }
    }

}
