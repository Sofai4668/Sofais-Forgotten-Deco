package net._sofai.fd.datagen;

import net._sofai.fd.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getRK(ModBlocks.STONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_WALL))
                .add(ModBlocks.getRK(ModBlocks.CRACKED_DEEPSLATE_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.CRACKED_DEEPSLATE_TILE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_ANDESITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DIORITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_GRANITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.PACKED_MUD_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_SANDSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_RED_SANDSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.CUT_SANDSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.CUT_RED_SANDSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.CRACKED_STONE_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.CRACKED_DEEPSLATE_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.CRACKED_DEEPSLATE_TILE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.PACKED_MUD_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.CUT_SANDSTONE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.CUT_RED_SANDSTONE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.CRACKED_STONE_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.CRACKED_DEEPSLATE_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.CRACKED_DEEPSLATE_TILE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.PACKED_MUD_SLAB))


                .add(ModBlocks.getRK(ModBlocks.POLISHED_BRICKS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.BIG_BRICKS))
                .add(ModBlocks.getRK(ModBlocks.BIG_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.BIG_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.BIG_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_BIG_BRICKS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_BIG_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_BIG_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_BIG_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.CHISELED_BRICKS))
        ;
        tag(BlockTags.MINEABLE_WITH_AXE)
        ;
        tag(BlockTags.MINEABLE_WITH_HOE)
                .add(ModBlocks.getRK(ModBlocks.RED_MOSS_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.RED_MOSS_CARPET))
                .add(ModBlocks.getRK(ModBlocks.ORANGE_MOSS_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.ORANGE_MOSS_CARPET))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_MOSS_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_MOSS_CARPET))
        ;
        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(ModBlocks.getRK(ModBlocks.GRAVEL_PATH))
                .add(ModBlocks.getRK(ModBlocks.GRAVEL_FARMLAND))
        ;



        tag(BlockTags.INCORRECT_FOR_WOODEN_TOOL)
        ;
        tag(BlockTags.INCORRECT_FOR_GOLD_TOOL)
        ;
        tag(BlockTags.INCORRECT_FOR_STONE_TOOL)
        ;
        tag(BlockTags.INCORRECT_FOR_COPPER_TOOL)
        ;
        tag(BlockTags.INCORRECT_FOR_IRON_TOOL)
        ;
        tag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
        ;
        tag(BlockTags.INCORRECT_FOR_NETHERITE_TOOL)
        ;

        tag(BlockTags.NEEDS_STONE_TOOL)
        ;
        tag(BlockTags.NEEDS_IRON_TOOL)
        ;
        tag(BlockTags.NEEDS_DIAMOND_TOOL)
        ;

        tag(BlockTags.REPLACEABLE)
                .add(ModBlocks.getRK(ModBlocks.ORANGE_SHRUB))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_SHRUB))
        ;
        tag(BlockTags.REPLACEABLE_BY_MUSHROOMS)
                .add(ModBlocks.getRK(ModBlocks.RED_MOSS_CARPET))
                .add(ModBlocks.getRK(ModBlocks.ORANGE_MOSS_CARPET))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_MOSS_CARPET))
                .add(ModBlocks.getRK(ModBlocks.ORANGE_SHRUB))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_SHRUB))
        ;
        tag(BlockTags.REPLACEABLE_BY_TREES)
                .add(ModBlocks.getRK(ModBlocks.RED_MOSS_CARPET))
                .add(ModBlocks.getRK(ModBlocks.ORANGE_MOSS_CARPET))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_MOSS_CARPET))
        ;
        tag(BlockTags.WASHED_AWAY_BY_FLUIDS)
                .add(ModBlocks.getRK(ModBlocks.RED_MOSS_CARPET))
                .add(ModBlocks.getRK(ModBlocks.ORANGE_MOSS_CARPET))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_MOSS_CARPET))
                .add(ModBlocks.getRK(ModBlocks.ORANGE_SHRUB))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_SHRUB))
        ;
        tag(BlockTags.BLOCKS_MOTION_NO_LEAVES)
                .add(ModBlocks.getRK(ModBlocks.RED_MOSS_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.ORANGE_MOSS_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_MOSS_BLOCK))
        ;
        tag(BlockTags.SNIFFER_DIGGABLE_BLOCK)
                .add(ModBlocks.getRK(ModBlocks.RED_MOSS_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.ORANGE_MOSS_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_MOSS_BLOCK))
        ;
        tag(BlockTags.ENCHANTMENT_POWER_TRANSMITTER)
                .add(ModBlocks.getRK(ModBlocks.ORANGE_SHRUB))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_SHRUB))
        ;
        tag(BlockTags.COMBINATION_STEP_SOUND_BLOCKS)
                .add(ModBlocks.getRK(ModBlocks.RED_MOSS_CARPET))
                .add(ModBlocks.getRK(ModBlocks.ORANGE_MOSS_CARPET))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_MOSS_CARPET))
        ;
        tag(BlockTags.BLOCKS_MOTION)
                .add(ModBlocks.getRK(ModBlocks.BIG_BRICKS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_BIG_BRICKS))
                .add(ModBlocks.getRK(ModBlocks.CHISELED_BRICKS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_BRICKS))

        ;

        /*tag(BlockTags.SUPPORTS_VEGETATION)
                .add(ModBlocks.getRK(ModBlocks.GRAVEL_FARMLAND))
        ;*/
        tag(BlockTags.SUPPORTS_CROPS)
                .add(ModBlocks.getRK(ModBlocks.GRAVEL_FARMLAND))
        ;
        tag(BlockTags.GROWS_CROPS)
                .add(ModBlocks.getRK(ModBlocks.GRAVEL_FARMLAND))
        ;




        tag(BlockTags.MOSS_BLOCKS)
                .add(ModBlocks.getRK(ModBlocks.RED_MOSS_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.ORANGE_MOSS_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_MOSS_BLOCK))
        ;
        tag(BlockTags.LEAVES)
                .add(ModBlocks.getRK(ModBlocks.LEAF_LITTER_BLOCK))
        ;
        tag(BlockTags.FALL_DAMAGE_RESETTING)
                .add(ModBlocks.getRK(ModBlocks.LEAF_LITTER_BLOCK))
        ;

        tag(BlockTags.DOORS)
        ;
        tag(BlockTags.MOB_INTERACTABLE_DOORS)
        ;
        tag(BlockTags.TRAPDOORS)
        ;
        tag(BlockTags.STAIRS)
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.CRACKED_STONE_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.CRACKED_DEEPSLATE_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.CRACKED_DEEPSLATE_TILE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.PACKED_MUD_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.CUT_SANDSTONE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.CUT_RED_SANDSTONE_STAIRS))

                .add(ModBlocks.getRK(ModBlocks.POLISHED_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.BIG_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_BIG_BRICK_STAIRS))
        ;
        tag(BlockTags.SLABS)
                .add(ModBlocks.getRK(ModBlocks.CRACKED_STONE_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.CRACKED_DEEPSLATE_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.CRACKED_DEEPSLATE_TILE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.PACKED_MUD_SLAB))

                .add(ModBlocks.getRK(ModBlocks.POLISHED_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.BIG_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_BIG_BRICK_SLAB))
        ;
        tag(BlockTags.WALLS)
                .add(ModBlocks.getRK(ModBlocks.STONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.CRACKED_STONE_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_WALL))
                .add(ModBlocks.getRK(ModBlocks.CRACKED_DEEPSLATE_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.CRACKED_DEEPSLATE_TILE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_ANDESITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DIORITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_GRANITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.PACKED_MUD_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_SANDSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_RED_SANDSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.CUT_SANDSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.CUT_RED_SANDSTONE_WALL))

                .add(ModBlocks.getRK(ModBlocks.POLISHED_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.BIG_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_BIG_BRICK_WALL))
        ;


        /*
        tag(BlockTags.CLIMBABLE)
        ;
        tag(BlockTags.NETHER_PORTAL_FRAME)
        ;

         */
    }
}