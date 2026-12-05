package com.amethita.candydimension.registry;

import com.amethita.candydimension.CandyDimension;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CandyDimension.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CANDY_DIMENSION =
            CREATIVE_MODE_TABS.register("candy_dimension", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.candy_dimension"))
                    .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
                    .icon(() -> ModItems.LOLLIPOP.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.CANDY_GRASS.get());
                        output.accept(ModBlocks.CANDY_DIRT.get());
                        output.accept(ModBlocks.STRAWBERRY_BLOCK.get());
                        output.accept(ModBlocks.CANDY_BRICKS.get());
                        output.accept(ModBlocks.SUGAR_ORE.get());
                        output.accept(ModBlocks.SWEET_CRYSTAL_BLOCK.get());
                        output.accept(ModBlocks.CHOCOLATE_BLOCK.get());
                        output.accept(ModBlocks.JELLY_BLOCK.get());
                        output.accept(ModItems.LOLLIPOP.get());
                        output.accept(ModItems.GUMMY_CANDY.get());
                        output.accept(ModItems.SWEET_CRYSTAL.get());
                        output.accept(ModItems.SUGAR_INGOT.get());
                        output.accept(ModItems.STRAWBERRY.get());
                        output.accept(ModItems.CHOCOLATE_BAR.get());
                        output.accept(ModItems.CANDY_HELMET.get());
                        output.accept(ModItems.CANDY_CHESTPLATE.get());
                        output.accept(ModItems.CANDY_LEGGINGS.get());
                        output.accept(ModItems.CANDY_BOOTS.get());
                    }).build());

    private ModCreativeTabs() {}
}
