package com.dragonsouls.registry;
import com.dragonsouls.DragonSouls;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
public final class DSItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, DragonSouls.MOD_ID);
    public static final RegistryObject<Item> SOUL_EXTRACTOR = ITEMS.register("soul_extractor", () -> new Item(new Item.Properties().stacksTo(1)));
    private DSItems() {}
}
