package net.Devon.tutorialmod.item;

import net.Devon.tutorialmod.TutorialMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TutorialMod.MODID);

    //Creates a tab in the creative menu that adds all these items. Items made by following tutorial have been left out.
    public static final RegistryObject<CreativeModeTab> TUTORIAL_TAB = CREATIVE_MODE_TABS.register("tutorial_tab",
            ()-> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.ESSENCE_OF_LIFE.get()))
                    .title(Component.translatable("creativetab.tutorial_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.ESSENCE_OF_LIFE.get());
                        pOutput.accept(ModItems.REFINED_LIFE_ESSENCE.get());
                        pOutput.accept(ModItems.ARTIFICIAL_SOUL.get());
                        pOutput.accept(ModItems.BREATH_OF_GOD.get());
                        pOutput.accept(ModItems.LIFE_ALLOY.get());

                        pOutput.accept((ModItems.LIVING_HELMET.get()));
                        pOutput.accept((ModItems.LIVING_CHESTPLATE.get()));
                        pOutput.accept((ModItems.LIVING_LEGGINGS.get()));
                        pOutput.accept((ModItems.LIVING_BOOTS.get()));
                        pOutput.accept((ModItems.LIVING_SWORD.get()));
                        pOutput.accept((ModItems.LIVING_PICKAXE.get()));
                        pOutput.accept((ModItems.LIVING_AXE.get()));
                        pOutput.accept((ModItems.LIVING_SHOVEL.get()));
                        pOutput.accept((ModItems.LIVING_HOE.get()));

                        pOutput.accept(ModItems.BEREFT_SOUL_SPAWN_EGG.get());

                        pOutput.accept(ModItems.IRON_WILL.get());
                        pOutput.accept(ModItems.GOLD_SUPREMACY.get());
                        pOutput.accept(ModItems.HUNTER_CLOAK.get());
                        pOutput.accept(ModItems.STALWART_DEFENSE.get());
                        pOutput.accept(ModItems.FIRE_PROOF_ROCK.get());
                        pOutput.accept(ModItems.PSEUDODEIFICATION.get());

//                        pOutput.accept(ModItems.CRUDE_SOUL.get());
//                        pOutput.accept(ModItems.CRUDE_SOUL2.get());
//                        pOutput.accept(ModItems.METAL_DETECTOR.get());
//                        pOutput.accept(ModItems.STRAWBERRY.get());
//
//                        pOutput.accept(ModBlocks.SOUL_BLOCK.get());
//                        pOutput.accept(ModBlocks.SPICE_BLOCK.get());
//                        pOutput.accept(ModBlocks.SOUND_BLOCK.get());
//
//                        pOutput.accept(ModBlocks.SPICE_ORE.get());
//                        pOutput.accept(ModBlocks.DEEPSLATE_SPICE_ORE.get());
//                        pOutput.accept(ModBlocks.NETHER_SPICE_ORE.get());
//                        pOutput.accept(ModBlocks.END_SPICE_ORE.get());
//                        pOutput.accept(ModBlocks.DEEPSLATE_ESSENCE_ORE.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
