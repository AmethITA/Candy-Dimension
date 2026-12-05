package com.amethita.candydimension.registry;

import com.amethita.candydimension.CandyDimension;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CandyDimension.MOD_ID);

    public static final DeferredItem<BlockItem> CANDY_GRASS = ITEMS.registerSimpleBlockItem("candy_grass", ModBlocks.CANDY_GRASS);
    public static final DeferredItem<BlockItem> CANDY_DIRT = ITEMS.registerSimpleBlockItem("candy_dirt", ModBlocks.CANDY_DIRT);
    public static final DeferredItem<BlockItem> STRAWBERRY_BLOCK = ITEMS.registerSimpleBlockItem("strawberry_block", ModBlocks.STRAWBERRY_BLOCK);
    public static final DeferredItem<BlockItem> CANDY_BRICKS = ITEMS.registerSimpleBlockItem("candy_bricks", ModBlocks.CANDY_BRICKS);

    public static final DeferredItem<Item> LOLLIPOP = ITEMS.registerSimpleItem("lollipop");
    public static final DeferredItem<Item> GUMMY_CANDY = ITEMS.registerSimpleItem("gummy_candy");
    public static final DeferredItem<Item> SWEET_CRYSTAL = ITEMS.registerSimpleItem("sweet_crystal");

    private ModItems() {}
}
