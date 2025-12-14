package com.xiaopiao.patternprovidersave.mixin.ae2;

import appeng.api.parts.IPart;
import appeng.api.parts.IPartItem;
import appeng.items.AEBaseItem;
import appeng.items.parts.PartItem;
import com.xiaopiao.patternprovidersave.util.SaveHandler;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

import java.util.List;


@Mixin(PartItem.class)
public abstract class PartItemMixin<T extends IPart> extends AEBaseItem implements IPartItem<T> {

    public PartItemMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack itemStack, @Nullable Level p_41422_, List<Component> components, TooltipFlag p_41424_) {
        super.appendHoverText(itemStack, p_41422_, components, p_41424_);
        SaveHandler.partTooltipTool(itemStack, components);
    }
}
