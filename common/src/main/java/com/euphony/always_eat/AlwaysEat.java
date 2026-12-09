package com.euphony.always_eat;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public final class AlwaysEat {
    public static final String MOD_ID = "always_eat";
    public static final TagKey<Item> BLACKLIST = TagKey.create(
        Registries.ITEM,
        ResourceLocation.fromNamespaceAndPath(MOD_ID, "blacklist")
    );

    public static void init() {
    }
}
