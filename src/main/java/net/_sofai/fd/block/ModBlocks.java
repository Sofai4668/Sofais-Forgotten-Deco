package net._sofai.fd.block;

import net._sofai.fd.SofaiSForgottenDeco;
import net._sofai.fd.block.custom.RedstoneLanternBlock;
import net._sofai.fd.worldgen.ModFeature;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Function;

public class ModBlocks {
    //New Block reg. -w-
    public static final Block RED_MOSS_BLOCK = registerBlockWithoutBlockItem("red_moss_block",
            properties -> new BonemealableFeaturePlacerBlock(ModFeature.RED_MOSS_PATCH_BONEMEAL,properties.ignitedByLava().mapColor(MapColor.COLOR_RED).strength(0.1F).sound(BlockSoundSets.MOSS).pushReaction(PushReaction.POPPED)));
    public static final Block RED_MOSS_CARPET = registerBlockWithoutBlockItem("red_moss_carpet",
            properties -> new CarpetBlock(properties.ignitedByLava().mapColor(RED_MOSS_BLOCK.defaultMapColor()).strength(0.1F).sound(BlockSoundSets.MOSS_CARPET).pushReaction(PushReaction.POPPED).noOcclusion()));
    public static final Block ORANGE_MOSS_BLOCK = registerBlockWithoutBlockItem("orange_moss_block",
            properties -> new BonemealableFeaturePlacerBlock(ModFeature.ORANGE_MOSS_PATCH_BONEMEAL,properties.ignitedByLava().mapColor(MapColor.COLOR_ORANGE).strength(0.1F).sound(BlockSoundSets.MOSS).pushReaction(PushReaction.POPPED)));
    public static final Block ORANGE_MOSS_CARPET = registerBlockWithoutBlockItem("orange_moss_carpet",
            properties -> new CarpetBlock(properties.ignitedByLava().mapColor(ORANGE_MOSS_BLOCK.defaultMapColor()).strength(0.1F).sound(BlockSoundSets.MOSS_CARPET).pushReaction(PushReaction.POPPED).noOcclusion()));
    public static final Block YELLOW_MOSS_BLOCK = registerBlockWithoutBlockItem("yellow_moss_block",
            properties -> new BonemealableFeaturePlacerBlock(ModFeature.YELLOW_MOSS_PATCH_BONEMEAL,properties.ignitedByLava().mapColor(MapColor.COLOR_YELLOW).strength(0.1F).sound(BlockSoundSets.MOSS).pushReaction(PushReaction.POPPED)));
    public static final Block YELLOW_MOSS_CARPET = registerBlockWithoutBlockItem("yellow_moss_carpet",
            properties -> new CarpetBlock(properties.ignitedByLava().mapColor(YELLOW_MOSS_BLOCK.defaultMapColor()).strength(0.1F).sound(BlockSoundSets.MOSS_CARPET).pushReaction(PushReaction.POPPED).noOcclusion()));

    //New plants
    public static final Block ORANGE_SHRUB = registerBlockWithoutBlockItem("orange_shrub",
            properties -> new BushBlock(properties.mapColor(MapColor.TERRACOTTA_ORANGE).replaceable().noCollision().instabreak().sound(BlockSoundSets.RED_SHRUB).ignitedByLava().pushReaction(PushReaction.POPPED)));
    public static final Block YELLOW_SHRUB = registerBlockWithoutBlockItem("yellow_shrub",
            properties -> new BushBlock(properties.mapColor(MapColor.TERRACOTTA_YELLOW).replaceable().noCollision().instabreak().sound(BlockSoundSets.RED_SHRUB).ignitedByLava().pushReaction(PushReaction.POPPED)));

    //other
    public static final Block LEAF_LITTER_BLOCK = registerBlock("leaf_litter_block",
            properties -> new ColoredFallingBlock(new ColorRGBA(-11715803),properties.ignitedByLava().mapColor(MapColor.PODZOL).noCollision().speedFactor(0.4F).jumpFactor(0.5F).friction(0.8F).fallDistanceReduction(100).strength(0.1F).sound(BlockSoundSets.LEAF_LITTER).pushReaction(PushReaction.PUSH).noOcclusion()));
    public static final Block GRAVEL_PATH = registerBlock("gravel_path",
            properties -> new PathBlock(Blocks.GRAVEL, properties.mapColor(MapColor.STONE).strength(0.6F).sound(BlockSoundSets.GRAVEL).isSuffocating(Blocks::always)));
    public static final Block GRAVEL_FARMLAND = registerBlock("gravel_farmland",
            properties -> new FarmlandBlock(Blocks.GRAVEL, properties.mapColor(MapColor.STONE).randomTicks().strength(0.6F).sound(BlockSoundSets.GRAVEL).isSuffocating(Blocks::always)));
    public static final Block REDSTONE_LANTERN = registerBlock("redstone_lantern",
            properties -> new RedstoneLanternBlock(properties.mapColor(MapColor.METAL).forceSolidOn().strength(3.5F).sound(BlockSoundSets.LANTERN).lightLevel((BlockState state) -> state.getValue(RedstoneLanternBlock.POWERED) ? 12 : 0).noOcclusion().pushReaction(PushReaction.POPPED)));


    //missing variants from vanilla
    public static final Block STONE_WALL = registerBlock("stone_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));
    public static final Block SMOOTH_STONE_STAIRS = registerBlock("smooth_stone_stairs",
            properties -> new StairBlock(Blocks.SMOOTH_STONE.defaultBlockState(),properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
    public static final Block SMOOTH_STONE_WALL = registerBlock("smooth_stone_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
    public static final Block CRACKED_STONE_BRICK_STAIRS = registerBlock("cracked_stone_brick_stairs",
            properties -> new StairBlock(Blocks.CRACKED_STONE_BRICKS.defaultBlockState(),properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));
    public static final Block CRACKED_STONE_BRICK_SLAB = registerBlock("cracked_stone_brick_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));
    public static final Block CRACKED_STONE_BRICK_WALL = registerBlock("cracked_stone_brick_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));

    public static final Block POLISHED_GRANITE_WALL = registerBlock("polished_granite_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));
    public static final Block POLISHED_DIORITE_WALL = registerBlock("polished_diorite_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));
    public static final Block POLISHED_ANDESITE_WALL = registerBlock("polished_andesite_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));

    public static final Block DEEPSLATE_STAIRS = registerBlock("deepslate_stairs",
            properties -> new StairBlock(Blocks.DEEPSLATE.defaultBlockState(), properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(BlockSoundSets.DEEPSLATE)));
    public static final Block DEEPSLATE_SLAB = registerBlock("deepslate_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(BlockSoundSets.DEEPSLATE)));
    public static final Block DEEPSLATE_WALL = registerBlock("deepslate_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(BlockSoundSets.DEEPSLATE)));
    public static final Block CRACKED_DEEPSLATE_BRICK_STAIRS = registerBlock("cracked_deepslate_brick_stairs",
            properties -> new StairBlock(Blocks.CRACKED_DEEPSLATE_BRICKS.defaultBlockState(),properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(BlockSoundSets.DEEPSLATE)));
    public static final Block CRACKED_DEEPSLATE_BRICK_SLAB = registerBlock("cracked_deepslate_brick_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(BlockSoundSets.DEEPSLATE)));
    public static final Block CRACKED_DEEPSLATE_BRICK_WALL = registerBlock("cracked_deepslate_brick_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(BlockSoundSets.DEEPSLATE)));
    public static final Block CRACKED_DEEPSLATE_TILE_STAIRS = registerBlock("cracked_deepslate_tile_stairs",
            properties -> new StairBlock(Blocks.CRACKED_DEEPSLATE_TILES.defaultBlockState(),properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(BlockSoundSets.DEEPSLATE)));
    public static final Block CRACKED_DEEPSLATE_TILE_SLAB = registerBlock("cracked_deepslate_tile_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(BlockSoundSets.DEEPSLATE)));
    public static final Block CRACKED_DEEPSLATE_TILE_WALL = registerBlock("cracked_deepslate_tile_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(BlockSoundSets.DEEPSLATE)));

    public static final Block PACKED_MUD_STAIRS = registerBlock("packed_mud_stairs",
            properties -> new StairBlock(Blocks.PACKED_MUD.defaultBlockState(),properties.mapColor(MapColor.DIRT).strength(1.0F, 3.0F).sound(BlockSoundSets.PACKED_MUD)));
    public static final Block PACKED_MUD_SLAB = registerBlock("packed_mud_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.DIRT).strength(1.0F, 3.0F).sound(BlockSoundSets.PACKED_MUD)));
    public static final Block PACKED_MUD_WALL = registerBlock("packed_mud_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.DIRT).strength(1.0F, 3.0F).sound(BlockSoundSets.PACKED_MUD)));

    public static final Block SMOOTH_SANDSTONE_WALL = registerBlock("smooth_sandstone_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.8F)));
    public static final Block CUT_SANDSTONE_STAIRS = registerBlock("cut_sandstone_stairs",
            properties -> new StairBlock(Blocks.CUT_SANDSTONE.defaultBlockState(), properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.8F)));
    public static final Block CUT_SANDSTONE_WALL = registerBlock("cut_sandstone_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.8F)));

    public static final Block SMOOTH_RED_SANDSTONE_WALL = registerBlock("smooth_red_sandstone_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.8F)));
    public static final Block CUT_RED_SANDSTONE_STAIRS = registerBlock("cut_red_sandstone_stairs",
            properties -> new StairBlock(Blocks.CUT_RED_SANDSTONE.defaultBlockState(), properties.mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.8F)));
    public static final Block CUT_RED_SANDSTONE_WALL = registerBlock("cut_red_sandstone_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.8F)));

//original additions to blocksetssss

    public static final Block POLISHED_STONE_BRICKS = registerBlock("polished_stone_bricks",
            properties -> new Block(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));
    public static final Block POLISHED_STONE_BRICK_STAIRS = registerBlock("polished_stone_brick_stairs",
            properties -> new StairBlock(ModBlocks.POLISHED_STONE_BRICKS.defaultBlockState(),properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));
    public static final Block POLISHED_STONE_BRICK_SLAB = registerBlock("polished_stone_brick_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));
    public static final Block POLISHED_STONE_BRICK_WALL = registerBlock("polished_stone_brick_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));

    public static final Block STONE_TILES = registerBlock("stone_tiles",
            properties -> new Block(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));
    public static final Block STONE_TILE_STAIRS = registerBlock("stone_tile_stairs",
            properties -> new StairBlock(ModBlocks.STONE_TILES.defaultBlockState(),properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));
    public static final Block STONE_TILE_SLAB = registerBlock("stone_tile_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));
    public static final Block STONE_TILE_WALL = registerBlock("stone_tile_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));

    public static final Block CHISELED_STONE = registerBlock("chiseled_stone",
            properties -> new Block(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));

    public static final Block STONE_PILLAR = registerBlock("stone_pillar",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));





    public static final Block POLISHED_BRICKS = registerBlock("polished_bricks",
            properties -> new Block(properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
    public static final Block POLISHED_BRICK_STAIRS = registerBlock("polished_brick_stairs",
            properties -> new StairBlock(ModBlocks.POLISHED_BRICKS.defaultBlockState(),properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
    public static final Block POLISHED_BRICK_SLAB = registerBlock("polished_brick_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
    public static final Block POLISHED_BRICK_WALL = registerBlock("polished_brick_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
    
    public static final Block BIG_BRICKS = registerBlock("big_bricks",
            properties -> new Block(properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
    public static final Block BIG_BRICK_STAIRS = registerBlock("big_brick_stairs",
            properties -> new StairBlock(ModBlocks.BIG_BRICKS.defaultBlockState(),properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
    public static final Block BIG_BRICK_SLAB = registerBlock("big_brick_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
    public static final Block BIG_BRICK_WALL = registerBlock("big_brick_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));

    public static final Block POLISHED_BIG_BRICKS = registerBlock("polished_big_bricks",
            properties -> new Block(properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
    public static final Block POLISHED_BIG_BRICK_STAIRS = registerBlock("polished_big_brick_stairs",
            properties -> new StairBlock(ModBlocks.POLISHED_BIG_BRICKS.defaultBlockState(),properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
    public static final Block POLISHED_BIG_BRICK_SLAB = registerBlock("polished_big_brick_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
    public static final Block POLISHED_BIG_BRICK_WALL = registerBlock("polished_big_brick_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));

    public static final Block CHISELED_BRICKS = registerBlock("chiseled_bricks",
            properties -> new Block(properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(SofaiSForgottenDeco.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(SofaiSForgottenDeco.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(SofaiSForgottenDeco.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(SofaiSForgottenDeco.MOD_ID, name)))));
    }

    private static Block registerBlockWithoutBlockItem(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(SofaiSForgottenDeco.MOD_ID, name))));
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(SofaiSForgottenDeco.MOD_ID, name), toRegister);
    }

    public static void registerModBlocks() {
        SofaiSForgottenDeco.LOGGER.info("Registering Blocks for " + SofaiSForgottenDeco.MOD_ID);
        //tabs and placement
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(output -> {
            output.insertAfter(Items.WILDFLOWERS, LEAF_LITTER_BLOCK);
            output.insertAfter(Items.GRAVEL, GRAVEL_FARMLAND, GRAVEL_PATH);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(output -> {
            output.insertAfter(Items.STONE_SLAB, STONE_WALL);
            output.insertAfter(Items.CRACKED_STONE_BRICKS, CRACKED_STONE_BRICK_STAIRS, CRACKED_STONE_BRICK_SLAB, CRACKED_STONE_BRICK_WALL);
            output.insertAfter(Items.SMOOTH_STONE, SMOOTH_STONE_STAIRS);
            output.insertAfter(Items.SMOOTH_STONE_SLAB, SMOOTH_STONE_WALL);
            output.insertAfter(Items.POLISHED_GRANITE_SLAB, POLISHED_GRANITE_WALL);
            output.insertAfter(Items.POLISHED_DIORITE_SLAB, POLISHED_DIORITE_WALL);
            output.insertAfter(Items.POLISHED_ANDESITE_SLAB, POLISHED_ANDESITE_WALL);
            output.insertAfter(Items.DEEPSLATE, DEEPSLATE_STAIRS, DEEPSLATE_SLAB, DEEPSLATE_WALL);
            output.insertAfter(Items.CRACKED_DEEPSLATE_BRICKS, CRACKED_DEEPSLATE_BRICK_STAIRS, CRACKED_DEEPSLATE_BRICK_SLAB, CRACKED_DEEPSLATE_BRICK_WALL);
            output.insertAfter(Items.CRACKED_DEEPSLATE_TILES, CRACKED_DEEPSLATE_TILE_STAIRS, CRACKED_DEEPSLATE_TILE_SLAB, CRACKED_DEEPSLATE_TILE_WALL);
            output.insertAfter(Items.PACKED_MUD, PACKED_MUD_STAIRS, PACKED_MUD_SLAB, PACKED_MUD_WALL);
            output.insertAfter(Items.SMOOTH_SANDSTONE_SLAB, SMOOTH_SANDSTONE_WALL);
            output.insertAfter(Items.CUT_SANDSTONE, CUT_SANDSTONE_STAIRS);
            output.insertAfter(Items.CUT_STANDSTONE_SLAB, CUT_SANDSTONE_WALL);
            output.insertAfter(Items.SMOOTH_RED_SANDSTONE_SLAB, SMOOTH_RED_SANDSTONE_WALL);
            output.insertAfter(Items.CUT_RED_SANDSTONE, CUT_RED_SANDSTONE_STAIRS);
            output.insertAfter(Items.CUT_RED_SANDSTONE_SLAB, CUT_RED_SANDSTONE_WALL);

            output.insertBefore(Items.STONE_BRICK_WALL, POLISHED_STONE_BRICKS, POLISHED_STONE_BRICK_STAIRS, POLISHED_STONE_BRICK_SLAB, POLISHED_STONE_BRICK_WALL, STONE_TILES, STONE_TILE_STAIRS, STONE_TILE_SLAB, STONE_TILE_WALL, CHISELED_STONE, STONE_PILLAR);

            output.insertBefore(Items.BRICKS, POLISHED_BRICKS, POLISHED_BRICK_STAIRS, POLISHED_BRICK_SLAB, POLISHED_BRICK_WALL, BIG_BRICKS, BIG_BRICK_STAIRS, BIG_BRICK_SLAB, BIG_BRICK_WALL, POLISHED_BIG_BRICKS, POLISHED_BIG_BRICK_STAIRS, POLISHED_BIG_BRICK_SLAB, POLISHED_BIG_BRICK_WALL);
            output.insertAfter(Items.BRICK_WALL, CHISELED_BRICKS);
        });
    }
    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }
}
