package com.amethita.candydimension;

import com.amethita.candydimension.registry.ModArmorMaterials;
import com.amethita.candydimension.registry.ModBlocks;
import com.amethita.candydimension.registry.ModCreativeTabs;
import com.amethita.candydimension.registry.ModItems;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(CandyDimension.MOD_ID)
public final class CandyDimension {
    public static final String MOD_ID = "candy_dimension";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CandyDimension(IEventBus modEventBus) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModArmorMaterials.ARMOR_MATERIALS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);
        LOGGER.info("Candy Dimension is loading!");
    }
}
