package com.emc.emcmulti;

/**
 * 两个加载器共用的纯 Java 逻辑（不直接引用 Minecraft 类）。
 * 加载器模块会把这些类打进各自的 JAR。
 */
public final class CommonEntry {
    public static final String MOD_ID = "emcmulti";

    private CommonEntry() {
    }

    public static String greeting() {
        return "EMC Test Multi 已就绪";
    }
}
