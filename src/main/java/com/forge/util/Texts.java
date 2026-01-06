package com.forge.util;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Texts {
    private Texts() {}

    public static String getDisplayName(ItemMeta meta) {
        if (meta == null) return "";
        return meta.hasDisplayName() ? meta.getDisplayName() : "";
    }

    public static void setDisplayName(ItemMeta meta, String name) {
        if (meta == null) return;
        meta.setDisplayName(name);
    }

    public static List<String> getLore(ItemMeta meta) {
        if (meta == null) return Collections.emptyList();
        List<String> lore = meta.getLore();
        return lore == null ? Collections.emptyList() : new ArrayList<>(lore);
    }

    public static void setLore(ItemMeta meta, List<String> lore) {
        if (meta == null) return;
        if (lore == null) lore = Collections.emptyList();
        meta.setLore(lore);
    }

    public static String stripColor(String s) {
        if (s == null) return "";
        return s.replaceAll("§[0-9A-FK-ORa-fk-or]", "");
    }

    public static Inventory createInventory(Player holder, int size, String title) {
        return Bukkit.createInventory(holder, size, title);
    }
}
