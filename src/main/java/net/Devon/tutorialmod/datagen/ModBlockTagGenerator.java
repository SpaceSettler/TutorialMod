package net.Devon.tutorialmod.datagen;

import net.Devon.tutorialmod.TutorialMod;
import net.Devon.tutorialmod.block.ModBlocks;
import net.Devon.tutorialmod.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator extends BlockTagsProvider {
    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, TutorialMod.MODID, existingFileHelper);
    }

    @Override //Defines tags to be added to blocks and items, but currently only blocks.
    protected void addTags(HolderLookup.Provider pProvider) {
        this.tag(ModTags.Blocks.METAL_DETECTOR_VALUABLES)
                .add(ModBlocks.SPICE_ORE.get()).addTags(Tags.Blocks.ORES);

        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.SPICE_BLOCK.get())
                .add(ModBlocks.SPICE_ORE.get())
                .add(ModBlocks.DEEPSLATE_SPICE_ORE.get())
                .add(ModBlocks.NETHER_SPICE_ORE.get())
                .add(ModBlocks.END_SPICE_ORE.get())
                .add(ModBlocks.SOUND_BLOCK.get())
                .add(ModBlocks.DEEPSLATE_ESSENCE_ORE.get());

        this.tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.SPICE_ORE.get())
                .add(ModBlocks.DEEPSLATE_ESSENCE_ORE.get());
        this.tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.SOUL_BLOCK.get());
        this.tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.NETHER_SPICE_ORE.get());
        this.tag(Tags.Blocks.NEEDS_NETHERITE_TOOL)
                .add(ModBlocks.END_SPICE_ORE.get());

    }
}
