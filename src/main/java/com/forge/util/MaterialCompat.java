package com.forge.util;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public final class MaterialCompat {
    // 1.12.2中彩色玻璃板使用STAINED_GLASS_PANE材质，通过数据值区分颜色
    // 返回带有正确颜色数据值的ItemStack
    public static Material lightGrayPane() { return safe("LIGHT_GRAY_STAINED_GLASS_PANE", Material.STAINED_GLASS_PANE); }
    public static Material greenPane() { return safe("GREEN_STAINED_GLASS_PANE", Material.STAINED_GLASS_PANE); }
    public static Material blackPane() { return safe("BLACK_STAINED_GLASS_PANE", Material.STAINED_GLASS_PANE); }
    public static Material purplePane() { return safe("PURPLE_STAINED_GLASS_PANE", Material.STAINED_GLASS_PANE); }
    public static Material yellowPane() { return safe("YELLOW_STAINED_GLASS_PANE", Material.STAINED_GLASS_PANE); }
    
    // 返回带有正确颜色数据值的ItemStack
    public static ItemStack purplePaneItem() {
        return new ItemStack(Material.STAINED_GLASS_PANE, 1, (short) 10); // 10是紫色
    }
    public static ItemStack greenPaneItem() {
        return new ItemStack(Material.STAINED_GLASS_PANE, 1, (short) 5); // 5是绿色
    }
    public static ItemStack yellowPaneItem() {
        return new ItemStack(Material.STAINED_GLASS_PANE, 1, (short) 4); // 4是黄色
    }
    public static ItemStack blackPaneItem() {
        return new ItemStack(Material.STAINED_GLASS_PANE, 1, (short) 15); // 15是黑色
    }
    public static ItemStack lightGrayPaneItem() {
        return new ItemStack(Material.STAINED_GLASS_PANE, 1, (short) 7); // 7是浅灰色
    }
    
    // 返回Material类型的方法
    public static Material amethystShard() { return Material.QUARTZ; }
    public static Material amethystCluster() { return Material.EMERALD; }
    public static Material rocket() { return Material.FIREWORK; }
    public static Material enderPearl() { return Material.ENDER_PEARL; }
    public static Material arrow() { return Material.ARROW; }
    public static Material anvil() { return Material.ANVIL; }
    
    private static Material safe(String name, Material fallback) {
        try { return Material.valueOf(name); } catch (Exception ignored) { return fallback; }
    }
}
