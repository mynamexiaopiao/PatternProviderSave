package com.xiaopiao.patternprovidersave.util;

import appeng.helpers.patternprovider.PatternProviderLogic;
import net.pedroksl.advanced_ae.common.logic.AdvPatternProviderLogic;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Helper {

    public static void clearReturnAndList(PatternProviderLogic logic){
        try {
            Class<? extends PatternProviderLogic> aClass = logic.getClass();

            Method clearReturnAndList = aClass.getMethod("clearReturnAndList");

            clearReturnAndList.invoke(logic);
        } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public static void clearAdvReturnAndList(AdvPatternProviderLogic logic){
        try {
            Class<?> aClass = logic.getClass();

            Method clearReturnAndList = aClass.getMethod("clearReturnAndList");

            clearReturnAndList.invoke(logic);
        } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
}
