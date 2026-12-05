package com.amethita.candydimension.registry;
import com.amethita.candydimension.CandyDimension;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
public final class ModBlocks {
 public static final DeferredRegister.Blocks BLOCKS=DeferredRegister.createBlocks(CandyDimension.MOD_ID);
 public static final DeferredBlock<Block> CANDY_GRASS=BLOCKS.registerSimpleBlock("candy_grass",BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).strength(0.6F).sound(SoundType.GRASS));
 public static final DeferredBlock<Block> CANDY_DIRT=BLOCKS.registerSimpleBlock("candy_dirt",BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).strength(0.5F).sound(SoundType.GRAVEL));
 public static final DeferredBlock<Block> STRAWBERRY_BLOCK=BLOCKS.registerSimpleBlock("strawberry_block",BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(1.2F).sound(SoundType.WOOL));
 public static final DeferredBlock<Block> CANDY_BRICKS=BLOCKS.registerSimpleBlock("candy_bricks",BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).strength(1.8F).sound(SoundType.STONE));
 public static final DeferredBlock<Block> SUGAR_ORE=BLOCKS.registerSimpleBlock("sugar_ore",BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(3.0F).requiresCorrectToolForDrops());
 public static final DeferredBlock<Block> SWEET_CRYSTAL_BLOCK=BLOCKS.registerSimpleBlock("sweet_crystal_block",BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(2.5F).requiresCorrectToolForDrops());
 public static final DeferredBlock<Block> CHOCOLATE_BLOCK=BLOCKS.registerSimpleBlock("chocolate_block",BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).strength(1.0F).sound(SoundType.WOOL));
 public static final DeferredBlock<Block> JELLY_BLOCK=BLOCKS.registerSimpleBlock("jelly_block",BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).strength(0.8F).sound(SoundType.SLIME_BLOCK));
 private ModBlocks(){}
}