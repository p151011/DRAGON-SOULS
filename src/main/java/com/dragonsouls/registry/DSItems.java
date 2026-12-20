package com.dragonsouls.registry;

import com.dragonsouls.DragonSouls;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class DSItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, DragonSouls.MOD_ID);

    public static final RegistryObject<Item> SOUL_EXTRACTOR =
            ITEMS.register("soul_extractor", () -> new Item(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> GOLDEN_DRAGON_SPAWN_EGG =
            ITEMS.register("golden_dragon_spawn_egg", () ->
                    new ForgeSpawnEggItem(DSEntities.GOLDEN_DRAGON, 0xD99B22, 0xFFF0A6, new Item.Properties()));

    public static final RegistryObject<Item> GOLDEN_DRAGON_SOUL = soul("golden_dragon_soul");
    public static final RegistryObject<Item> SHADOW_DRAGON_SOUL = soul("shadow_dragon_soul");
    public static final RegistryObject<Item> FROST_DRAGON_SOUL = soul("frost_dragon_soul");
    public static final RegistryObject<Item> INFERNO_DRAGON_SOUL = soul("inferno_dragon_soul");
    public static final RegistryObject<Item> NATURE_DRAGON_SOUL = soul("nature_dragon_soul");
    public static final RegistryObject<Item> COSMIC_DRAGON_SOUL = soul("cosmic_dragon_soul");
    public static final RegistryObject<Item> GOD_DRAGON_SOUL = soul("god_dragon_soul");

    private static RegistryObject<Item> soul(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties().stacksTo(1)));
    }

    private DSItems() {}
}
