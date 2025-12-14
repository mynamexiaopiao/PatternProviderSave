package com.xiaopiao.patternprovidersave.util;

import net.minecraft.ChatFormatting;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Map;

public class SaveHandler {
    public static void blockTooltipTool(ItemStack itemStack, List<Component> components ) {
        CompoundTag compoundtag = BlockItem.getBlockEntityData(itemStack);
        tooltipTool(compoundtag , components );
    }
    public static void partTooltipTool(ItemStack itemStack, List<Component> components ) {
        CompoundTag compoundtag = itemStack.getTag();
        tooltipTool(compoundtag , components );
    }

    private static void tooltipTool(CompoundTag compoundtag , List<Component> components ) {
        if (compoundtag != null) {
            if (compoundtag.contains("Items", 9)) {
                int slotCount = 27;
                if (compoundtag.contains("slotCount")) {
                    slotCount = compoundtag.getInt("slotCount");
                }
                NonNullList<ItemStack> nonnulllist = NonNullList.withSize(slotCount, ItemStack.EMPTY);
                ContainerHelper.loadAllItems(compoundtag, nonnulllist);
                java.util.Map<ItemStack, Integer> itemCountMap = new java.util.HashMap<>();

                // 统计相同物品
                for (ItemStack itemstack : nonnulllist) {
                    if (!itemstack.isEmpty()) {
                        boolean found = false;
                        for (ItemStack key : itemCountMap.keySet()) {
                            if (ItemStack.isSameItemSameTags(key, itemstack)) {
                                itemCountMap.put(key, itemCountMap.get(key) + itemstack.getCount());
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            itemCountMap.put(itemstack, itemstack.getCount());
                        }
                    }
                }

                int displayedItems = 0;
                // 显示前几个不同的物品
                for (Map.Entry<ItemStack, Integer> entry : itemCountMap.entrySet()) {
                    if (displayedItems >= 4) {
                        break;
                    }
                    ItemStack itemstack = entry.getKey();
                    int count = entry.getValue();
                    MutableComponent mutablecomponent = itemstack.getHoverName().copy();
                    mutablecomponent.append(" x").append(String.valueOf(count));
                    components.add(mutablecomponent);
                    displayedItems++;
                }

                if (itemCountMap.size() > displayedItems) {
                    components.add(Component.translatable("container.shulkerBox.more", itemCountMap.size() - displayedItems).withStyle(ChatFormatting.ITALIC));
                }
            }
        }
    }

}
