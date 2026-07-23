package net.Devon.tutorialmod.item;

import net.Devon.tutorialmod.TutorialMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.common.TierSortingRegistry;

import java.util.List;

public class ModToolTiers {

    public static final Tier LIVING = TierSortingRegistry.registerTier(
            //Add new tool tier called Living that defines the attributes of the living tools
            new ForgeTier(3, 1000, 6f, 2f, 18,
                    BlockTags.NEEDS_DIAMOND_TOOL, () -> Ingredient.of(ModItems.LIFE_ALLOY.get())),
            new ResourceLocation(TutorialMod.MODID, "living"), List.of(Tiers.IRON), List.of(Tiers.DIAMOND));

}