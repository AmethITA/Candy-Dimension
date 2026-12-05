package com.amethita.candydimension.registry;

import com.amethita.candydimension.CandyDimension;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ArmorItem;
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
    public static final DeferredItem<BlockItem> SUGAR_ORE = ITEMS.registerSimpleBlockItem("sugar_ore", ModBlocks.SUGAR_ORE);
    public static final DeferredItem<BlockItem> SWEET_CRYSTAL_BLOCK = ITEMS.registerSimpleBlockItem("sweet_crystal_block", ModBlocks.SWEET_CRYSTAL_BLOCK);
    public static final DeferredItem<BlockItem> CHOCOLATE_BLOCK = ITEMS.registerSimpleBlockItem("chocolate_block", ModBlocks.CHOCOLATE_BLOCK);
    public static final DeferredItem<BlockItem> JELLY_BLOCK = ITEMS.registerSimpleBlockItem("jelly_block", ModBlocks.JELLY_BLOCK);

    public static final DeferredItem<Item> LOLLIPOP = ITEMS.register("lollipop",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).alwaysEdible().build())));
    public static final DeferredItem<Item> GUMMY_CANDY = ITEMS.register("gummy_candy",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.2F).alwaysEdible().build())));
    public static final DeferredItem<Item> SWEET_CRYSTAL = ITEMS.registerSimpleItem("sweet_crystal");
    public static final DeferredItem<Item> SUGAR_INGOT = ITEMS.registerSimpleItem("sugar_ingot");
    public static final DeferredItem<Item> STRAWBERRY = ITEMS.register("strawberry",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.4F).build())));
    public static final DeferredItem<Item> CHOCOLATE_BAR = ITEMS.register("chocolate_bar",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.6F).build())));

    public static final DeferredItem<ArmorItem> CANDY_HELMET = ITEMS.register("candy_helmet",
            () -> new ArmorItem(ModArmorMaterials.CANDY_ARMOR, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(33))));
    public static final DeferredItem<ArmorItem> CANDY_CHESTPLATE = ITEMS.register("candy_chestplate",
            () -> new ArmorItem(ModArmorMaterials.CANDY_ARMOR, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(33))));
    public static final DeferredItem<ArmorItem> CANDY_LEGGINGS = ITEMS.register("candy_leggings",
            () -> new ArmorItem(ModArmorMaterials.CANDY_ARMOR, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(33))));
    public static final DeferredItem<ArmorItem> CANDY_BOOTS = ITEMS.register("candy_boots",
            () -> new ArmorItem(ModArmorMaterials.CANDY_ARMOR, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(33))));

    private ModItems() {}
}
