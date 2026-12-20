package com.dragonsouls;

import com.dragonsouls.registry.DSEntities;
import com.dragonsouls.registry.DSItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(DragonSouls.MOD_ID)
public class DragonSouls {
    public static final String MOD_ID = "dragonsouls";

    public DragonSouls() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        DSItems.ITEMS.register(modEventBus);
        DSEntities.ENTITIES.register(modEventBus);
    }
}
