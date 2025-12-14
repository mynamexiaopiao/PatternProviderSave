package com.xiaopiao.patternprovidersave.comapt.ae2ex;

import appeng.api.parts.IPart;
import appeng.api.parts.PartHelper;
import appeng.util.SettingsFrom;
import com.glodblock.github.extendedae.common.parts.PartExPatternProvider;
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

@Mod.EventBusSubscriber
public class ExAEPartEvent {
    @SubscribeEvent
    public static void des(BlockEvent.BreakEvent event){

        if (!ModList.get().isLoaded("expatternprovider")){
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
                    if (part instanceof PartExPatternProvider providerPart) {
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
