package net.Devon.tutorialmod.datagen;

import net.Devon.tutorialmod.TutorialMod;
import net.Devon.tutorialmod.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, TutorialMod.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        simpleItem(ModItems.CRUDE_SOUL);
        simpleItem(ModItems.CRUDE_SOUL2);
        simpleItem(ModItems.STRAWBERRY);
        simpleItem(ModItems.PINE_CONE);
        simpleItem(ModItems.METAL_DETECTOR);



        simpleItem(ModItems.ESSENCE_OF_LIFE);
        simpleItem(ModItems.REFINED_LIFE_ESSENCE);
        simpleItem(ModItems.ARTIFICIAL_SOUL);
        simpleItem(ModItems.BREATH_OF_GOD);
        simpleItem(ModItems.LIFE_ALLOY);

        simpleItem(ModItems.IRON_WILL);
        simpleItem(ModItems.GOLD_SUPREMACY);
        simpleItem(ModItems.HUNTER_CLOAK);
        simpleItem(ModItems.STALWART_DEFENSE);
        simpleItem(ModItems.FIRE_PROOF_ROCK);
        simpleItem(ModItems.PSEUDODEIFICATION);

        handheldItem(ModItems.LIVING_SWORD);
        handheldItem(ModItems.LIVING_PICKAXE);
        handheldItem(ModItems.LIVING_AXE);
        handheldItem(ModItems.LIVING_SHOVEL);
        handheldItem(ModItems.LIVING_HOE);

        simpleItem(ModItems.LIVING_HELMET);
        simpleItem(ModItems.LIVING_CHESTPLATE);
        simpleItem(ModItems.LIVING_LEGGINGS);
        simpleItem(ModItems.LIVING_BOOTS);

        withExistingParent(ModItems.BEREFT_SOUL_SPAWN_EGG.getId().getPath() ,mcLoc("item/template_spawn_egg"));
    }

    private ItemModelBuilder simpleItem(RegistryObject<Item> itemRegistryObject) { //Defines JSON files for items, including their path and structure
        return withExistingParent(itemRegistryObject.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(TutorialMod.MODID, "item/" + itemRegistryObject.getId().getPath()));
    }
    private ItemModelBuilder handheldItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/handheld")).texture("layer0",
                new ResourceLocation(TutorialMod.MODID,"item/" + item.getId().getPath()));
    }
}
