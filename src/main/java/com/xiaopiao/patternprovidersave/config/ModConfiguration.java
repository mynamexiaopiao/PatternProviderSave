package com.xiaopiao.patternprovidersave.config;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;

public class ModConfiguration {
    
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;
    
    // 配置选项
    public static final ForgeConfigSpec.BooleanValue SAVE_PATTERNS_IN_CREATIVE;
    public static final ForgeConfigSpec.BooleanValue SHOW_PATTERN_TOOLTIP;
    public static final ForgeConfigSpec.IntValue MAX_TOOLTIP_ITEMS;
    public static final ForgeConfigSpec.BooleanValue CLEAR_RETURN_INV_ON_PLACE;
    
    static {
        BUILDER.push("General Settings");
        
        SAVE_PATTERNS_IN_CREATIVE = BUILDER
            .comment("Save patterns when breaking pattern providers in creative mode")
            .define("saveInCreative", true);
            
        SHOW_PATTERN_TOOLTIP = BUILDER
            .comment("Show pattern contents in item tooltip")
            .define("showTooltip", true);
            
        MAX_TOOLTIP_ITEMS = BUILDER
            .comment("Maximum number of different items to show in tooltip")
            .defineInRange("maxTooltipItems", 4, 1, 10);
            
        CLEAR_RETURN_INV_ON_PLACE = BUILDER
            .comment("Clear return inventory when placing pattern provider")
            .define("clearReturnInvOnPlace", true);
        
        BUILDER.pop();
        SPEC = BUILDER.build();
    }
    
    /**
     * 注册配置
     */
    public static void register() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, SPEC);
    }
}
