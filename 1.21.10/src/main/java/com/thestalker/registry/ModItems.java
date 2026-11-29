package com.thestalker.registry;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public class ModItems {
    private static final ResourceKey<Item> SPAWN_EGG_KEY = ResourceKey.create(
            BuiltInRegistries.ITEM.key(),
            ResourceLocation.fromNamespaceAndPath("stalker", "stalker_spawn_egg"));

    public static final Item STALKER_SPAWN_EGG = Registry.register(
            BuiltInRegistries.ITEM,
            SPAWN_EGG_KEY,
            new SpawnEggItem(new Item.Properties()
                    .setId(SPAWN_EGG_KEY)
                    .spawnEgg(ModEntities.STALKER)));

    private static final ResourceKey<CreativeModeTab> SPAWN_EGGS_KEY =
            ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(),
                    ResourceLocation.withDefaultNamespace("spawn_eggs"));

    public static void init() {
        ItemGroupEvents.modifyEntriesEvent(SPAWN_EGGS_KEY).register(entries ->
                entries.accept(STALKER_SPAWN_EGG));
    }
}
