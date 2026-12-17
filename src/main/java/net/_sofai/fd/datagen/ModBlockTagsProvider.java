package net._sofai.fd.datagen;

import net._sofai.fd.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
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
        tag(BlockTags.MOSS_REPLACEABLE)
        ;
        tag(BlockTags.ANCIENT_CITY_REPLACEABLE)
        ;
        tag(BlockTags.BENEATH_TREE_PODZOL_REPLACEABLE)
        ;


        tag(BlockTags.BLOCKS_LAVA_FIRE_SPREAD)
        ;
        tag(BlockTags.BLOCKS_FLUID_FLOW)
        ;
        tag(BlockTags.WASHED_AWAY_BY_FLUIDS)
                .add(ModBlocks.getRK(ModBlocks.RED_MOSS_CARPET))
                .add(ModBlocks.getRK(ModBlocks.ORANGE_MOSS_CARPET))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_MOSS_CARPET))
                .add(ModBlocks.getRK(ModBlocks.ORANGE_SHRUB))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_SHRUB))
        ;

        tag(BlockTags.ICE_MELTS_WHEN_DESTROYED_ABOVE)
        ;

        tag(BlockTags.BLOCKS_MOTION_IN_HEIGHTMAP_NO_LEAVES)
        ;
        tag(BlockTags.BLOCKS_MOTION_NO_LEAVES)
                .add(ModBlocks.getRK(ModBlocks.RED_MOSS_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.ORANGE_MOSS_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_MOSS_BLOCK))
        ;
        tag(BlockTags.BLOCKS_MOTION)
        ;
        tag(BlockTags.BLOCKS_DOLPHIN_JUMP)
        ;
        tag(BlockTags.SNIFFER_DIGGABLE_BLOCK)
                .add(ModBlocks.getRK(ModBlocks.RED_MOSS_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.ORANGE_MOSS_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_MOSS_BLOCK))
        ;
        tag(BlockTags.CAUSES_SUFFOCATION)
        ;

        tag(BlockTags.ENTITIES_CAN_TELEPORT_TO)
        ;
        tag(BlockTags.COMBINATION_STEP_SOUND_BLOCKS)
                .add(ModBlocks.getRK(ModBlocks.RED_MOSS_CARPET))
                .add(ModBlocks.getRK(ModBlocks.ORANGE_MOSS_CARPET))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_MOSS_CARPET))
        ;
        tag(BlockTags.ENCHANTMENT_POWER_TRANSMITTER)
                .add(ModBlocks.getRK(ModBlocks.ORANGE_SHRUB))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_SHRUB))
        ;



        tag(BlockTags.MOSS_BLOCKS)
                .add(ModBlocks.getRK(ModBlocks.RED_MOSS_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.ORANGE_MOSS_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.YELLOW_MOSS_BLOCK))
        ;
        tag(BlockTags.DOORS)
        ;
        tag(BlockTags.MOB_INTERACTABLE_DOORS)
        ;
        tag(BlockTags.TRAPDOORS)
        ;
        tag(BlockTags.STAIRS)
        ;
        tag(BlockTags.SLABS)
        ;
        tag(BlockTags.WALLS)
        ;
    }
}