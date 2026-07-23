package net.Devon.tutorialmod.datagen;

import net.Devon.tutorialmod.TutorialMod;
import net.Devon.tutorialmod.block.ModBlocks;
import net.Devon.tutorialmod.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider {
    private static final List<ItemLike> SOUL_SMELTABLES = List.of(ModItems.CRUDE_SOUL2.get(), //List of items that can be smelted.
            ModBlocks.SPICE_ORE.get(), ModBlocks.DEEPSLATE_SPICE_ORE.get(), ModBlocks.NETHER_SPICE_ORE.get(), ModBlocks.END_SPICE_ORE.get());

    public ModRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> pWriter) {
        //Uses list of smeltables and then provides the output of smelting those items.
        oreBlasting(pWriter, SOUL_SMELTABLES, RecipeCategory.MISC, ModItems.CRUDE_SOUL2.get(), 0.25f, 100, "soul");
        oreSmelting(pWriter, SOUL_SMELTABLES, RecipeCategory.MISC, ModItems.CRUDE_SOUL2.get(), 0.25f, 200, "soul");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.CRUDE_SOUL.get(), 9) //Resulting items in a shapeless recipe that takes one item anywhere in the grid
                .requires(ModBlocks.SOUL_BLOCK.get())
                .unlockedBy(getHasName(ModBlocks.SOUL_BLOCK.get()), has(ModBlocks.SOUL_BLOCK.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.SOUL_BLOCK.get()) //Resulting item of a shaped recipe in the form of a 3x3
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.CRUDE_SOUL.get())
                .unlockedBy(getHasName(ModItems.CRUDE_SOUL.get()), has(ModItems.CRUDE_SOUL.get()))
                .save(pWriter);



        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.REFINED_LIFE_ESSENCE.get())
                .pattern("#$#")
                .pattern("$?$")
                .pattern("#$#")
                .define('#', ModItems.ESSENCE_OF_LIFE.get())
                .define('$', Items.BLAZE_POWDER)
                .define('?', Items.DIAMOND_BLOCK)
                .unlockedBy(getHasName(ModItems.ESSENCE_OF_LIFE.get()), has(ModItems.ESSENCE_OF_LIFE.get()))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ARTIFICIAL_SOUL.get())
                .pattern("#$#")
                .pattern("$?$")
                .pattern("#$#")
                .define('#', Items.SOUL_SAND)
                .define('$', Items.ECHO_SHARD)
                .define('?', ModItems.REFINED_LIFE_ESSENCE.get())
                .unlockedBy(getHasName(Items.ECHO_SHARD), has(Items.ECHO_SHARD))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.BREATH_OF_GOD.get())
                .pattern("#$#")
                .pattern("$?$")
                .pattern("#$#")
                .define('#', ModItems.ARTIFICIAL_SOUL.get())
                .define('$', Items.DRAGON_BREATH)
                .define('?', Items.CONDUIT)
                .unlockedBy(getHasName(Items.DRAGON_BREATH), has(Items.DRAGON_BREATH))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.LIFE_ALLOY.get())
                        .requires(Items.IRON_INGOT)
                        .requires(ModItems.ESSENCE_OF_LIFE.get())
                        .unlockedBy(getHasName(ModItems.ESSENCE_OF_LIFE.get()), has(ModItems.ESSENCE_OF_LIFE.get()))
                        .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.LIVING_HELMET.get())
                .pattern("   ")
                .pattern("###")
                .pattern("# #")
                .define('#', ModItems.LIFE_ALLOY.get())
                .unlockedBy(getHasName(ModItems.LIFE_ALLOY.get()), has(ModItems.LIFE_ALLOY.get()))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.LIVING_CHESTPLATE.get())
                .pattern("# #")
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.LIFE_ALLOY.get())
                .unlockedBy(getHasName(ModItems.LIFE_ALLOY.get()), has(ModItems.LIFE_ALLOY.get()))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.LIVING_LEGGINGS.get())
                .pattern("###")
                .pattern("# #")
                .pattern("# #")
                .define('#', ModItems.LIFE_ALLOY.get())
                .unlockedBy(getHasName(ModItems.LIFE_ALLOY.get()), has(ModItems.LIFE_ALLOY.get()))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.LIVING_BOOTS.get())
                .pattern("   ")
                .pattern("# #")
                .pattern("# #")
                .define('#', ModItems.LIFE_ALLOY.get())
                .unlockedBy(getHasName(ModItems.LIFE_ALLOY.get()), has(ModItems.LIFE_ALLOY.get()))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.LIVING_SWORD.get())
                .pattern("#")
                .pattern("#")
                .pattern("$")
                .define('#', ModItems.LIFE_ALLOY.get())
                .define('$',Items.STICK)
                .unlockedBy(getHasName(ModItems.LIFE_ALLOY.get()), has(ModItems.LIFE_ALLOY.get()))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.LIVING_PICKAXE.get())
                .pattern("###")
                .pattern(" $ ")
                .pattern(" $ ")
                .define('#', ModItems.LIFE_ALLOY.get())
                .define('$',Items.STICK)
                .unlockedBy(getHasName(ModItems.LIFE_ALLOY.get()), has(ModItems.LIFE_ALLOY.get()))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.LIVING_AXE.get())
                .pattern("##")
                .pattern("#$")
                .pattern(" $")
                .define('#', ModItems.LIFE_ALLOY.get())
                .define('$',Items.STICK)
                .unlockedBy(getHasName(ModItems.LIFE_ALLOY.get()), has(ModItems.LIFE_ALLOY.get()))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.LIVING_SHOVEL.get())
                .pattern("#")
                .pattern("$")
                .pattern("$")
                .define('#', ModItems.LIFE_ALLOY.get())
                .define('$',Items.STICK)
                .unlockedBy(getHasName(ModItems.LIFE_ALLOY.get()), has(ModItems.LIFE_ALLOY.get()))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.LIVING_HOE.get())
                .pattern("##")
                .pattern(" $")
                .pattern(" $")
                .define('#', ModItems.LIFE_ALLOY.get())
                .define('$',Items.STICK)
                .unlockedBy(getHasName(ModItems.LIFE_ALLOY.get()), has(ModItems.LIFE_ALLOY.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.IRON_WILL.get())
                .pattern("#1#")
                .pattern("2$3")
                .pattern("#4#")
                .define('#', Items.IRON_BLOCK)
                .define('$', ModItems.REFINED_LIFE_ESSENCE.get())
                .define('1', Items.IRON_HELMET)
                .define('2', Items.IRON_CHESTPLATE)
                .define('3', Items.IRON_LEGGINGS)
                .define('4', Items.IRON_BOOTS)
                .unlockedBy(getHasName(ModItems.REFINED_LIFE_ESSENCE.get()), has(ModItems.REFINED_LIFE_ESSENCE.get()))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.GOLD_SUPREMACY.get())
                .pattern("#1#")
                .pattern("2$3")
                .pattern("#4#")
                .define('#', Items.GOLD_BLOCK)
                .define('$', ModItems.REFINED_LIFE_ESSENCE.get())
                .define('1', Items.GOLDEN_HELMET)
                .define('2', Items.GOLDEN_CHESTPLATE)
                .define('3', Items.GOLDEN_LEGGINGS)
                .define('4', Items.GOLDEN_BOOTS)
                .unlockedBy(getHasName(ModItems.REFINED_LIFE_ESSENCE.get()), has(ModItems.REFINED_LIFE_ESSENCE.get()))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.HUNTER_CLOAK.get())
                .pattern("#1#")
                .pattern("2#3")
                .pattern("#4#")
                .define('#', ModItems.REFINED_LIFE_ESSENCE.get())
                .define('1', Items.LEATHER_HELMET)
                .define('2', Items.LEATHER_CHESTPLATE)
                .define('3', Items.LEATHER_LEGGINGS)
                .define('4', Items.LEATHER_BOOTS)
                .unlockedBy(getHasName(ModItems.REFINED_LIFE_ESSENCE.get()), has(ModItems.REFINED_LIFE_ESSENCE.get()))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.STALWART_DEFENSE.get())
                .pattern("#1#")
                .pattern("2$3")
                .pattern("#4#")
                .define('#', ModItems.ARTIFICIAL_SOUL.get())
                .define('$', ModItems.IRON_WILL.get())
                .define('1', Items.DIAMOND_HELMET)
                .define('2', Items.DIAMOND_CHESTPLATE)
                .define('3', Items.DIAMOND_LEGGINGS)
                .define('4', Items.DIAMOND_BOOTS)
                .unlockedBy(getHasName(ModItems.ARTIFICIAL_SOUL.get()), has(ModItems.ARTIFICIAL_SOUL.get()))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.FIRE_PROOF_ROCK.get())
                .pattern("#1#")
                .pattern("2$3")
                .pattern("#4#")
                .define('#', ModItems.ARTIFICIAL_SOUL.get())
                .define('$', Items.MAGMA_BLOCK)
                .define('1', Items.NETHERITE_HELMET)
                .define('2', Items.NETHERITE_CHESTPLATE)
                .define('3', Items.NETHERITE_LEGGINGS)
                .define('4', Items.NETHERITE_BOOTS)
                .unlockedBy(getHasName(ModItems.ARTIFICIAL_SOUL.get()), has(ModItems.ARTIFICIAL_SOUL.get()))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.PSEUDODEIFICATION.get())
                .pattern("#1#")
                .pattern("2$3")
                .pattern("#4#")
                .define('#', ModItems.ARTIFICIAL_SOUL.get())
                .define('$', ModItems.BREATH_OF_GOD.get())
                .define('1', ModItems.HUNTER_CLOAK.get())
                .define('2', ModItems.GOLD_SUPREMACY.get())
                .define('3', ModItems.STALWART_DEFENSE.get())
                .define('4', ModItems.FIRE_PROOF_ROCK.get())
                .unlockedBy(getHasName(ModItems.BREATH_OF_GOD.get()), has(ModItems.BREATH_OF_GOD.get()))
                .save(pWriter);
    }

    //Redefines certain generic Minecraft functions to be usable with modded items by mainly changing the save function to use MODID.
    protected static void oreSmelting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTIme, String pGroup) {
        oreCooking(pFinishedRecipeConsumer, RecipeSerializer.SMELTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTIme, pGroup, "_from_smelting");
    }

    protected static void oreBlasting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup) {
        oreCooking(pFinishedRecipeConsumer, RecipeSerializer.BLASTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTime, pGroup, "_from_blasting");
    }

    protected static void oreCooking(Consumer<FinishedRecipe> pFinishedRecipeConsumer, RecipeSerializer<? extends AbstractCookingRecipe> pCookingSerializer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup, String pRecipeName) {
        for(ItemLike itemlike : pIngredients) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), pCategory, pResult, pExperience, pCookingTime, pCookingSerializer).group(pGroup).unlockedBy(getHasName(itemlike), has(itemlike)).save(pFinishedRecipeConsumer, TutorialMod.MODID + ":" + (pResult) + pRecipeName + "_" + getItemName(itemlike));
        }

    }

}
