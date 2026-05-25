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
        simpleItem(ModItems.IRON_WILL);
        simpleItem(ModItems.GOLD_SUPREMACY);
        simpleItem(ModItems.HUNTER_CLOAK);
        simpleItem(ModItems.STALWART_DEFENSE);
        simpleItem(ModItems.FIRE_PROOF_ROCK);
        simpleItem(ModItems.PSEUDODEIFICATION);
    }

    private ItemModelBuilder simpleItem(RegistryObject<Item> itemRegistryObject) { //Defines JSON files for items, including their path and structure
        return withExistingParent(itemRegistryObject.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(TutorialMod.MODID, "item/" + itemRegistryObject.getId().getPath()));
    }
}
