package net.Devon.tutorialmod.datagen;

import net.Devon.tutorialmod.TutorialMod;
import net.Devon.tutorialmod.block.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, TutorialMod.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ModBlocks.SOUL_BLOCK);
        blockWithItem(ModBlocks.SPICE_BLOCK);

        blockWithItem(ModBlocks.SPICE_ORE);
        blockWithItem(ModBlocks.DEEPSLATE_SPICE_ORE);
        blockWithItem(ModBlocks.NETHER_SPICE_ORE);
        blockWithItem(ModBlocks.END_SPICE_ORE);

        blockWithItem(ModBlocks.SOUND_BLOCK);


        blockWithItem(ModBlocks.DEEPSLATE_ESSENCE_ORE);
    }

    private void blockWithItem(RegistryObject<Block> blockRegistryObject) { //Defines how to generate block state files.
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }
}
