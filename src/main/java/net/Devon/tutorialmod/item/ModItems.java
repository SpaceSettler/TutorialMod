package net.Devon.tutorialmod.item;

import net.Devon.tutorialmod.TutorialMod;
import net.Devon.tutorialmod.item.custom.FuelItem;
import net.Devon.tutorialmod.item.custom.MetalDetectorItem;
import net.Devon.tutorialmod.item.custom.SoulTypeItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems { //Registers all modded items
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TutorialMod.MODID);

    public static final RegistryObject<Item> ESSENCE_OF_LIFE = ITEMS.register("essence_of_life",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> REFINED_LIFE_ESSENCE = ITEMS.register("refined_life_essence",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> IRON_WILL = ITEMS.register("iron_will",
            () -> new SoulTypeItem(new Item.Properties()));
    public static final RegistryObject<Item> GOLD_SUPREMACY = ITEMS.register("gold_supremacy",
            () -> new SoulTypeItem(new Item.Properties()));
    public static final RegistryObject<Item> HUNTER_CLOAK = ITEMS.register("hunter_cloak",
            () -> new SoulTypeItem(new Item.Properties()));
    public static final RegistryObject<Item> STALWART_DEFENSE = ITEMS.register("stalwart_defense",
            () -> new SoulTypeItem(new Item.Properties()));
    public static final RegistryObject<Item> FIRE_PROOF_ROCK = ITEMS.register("fire_proof_rock",
            () -> new SoulTypeItem(new Item.Properties()));
    public static final RegistryObject<Item> PSEUDODEIFICATION = ITEMS.register("pseudodeification",
            () -> new SoulTypeItem(new Item.Properties()));
    public static final RegistryObject<Item> ARTIFICIAL_SOUL = ITEMS.register("artificial_soul",
            ()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> BREATH_OF_GOD = ITEMS.register("breath_of_god",
            ()-> new Item(new Item.Properties()));


    public static final RegistryObject<Item> CRUDE_SOUL = ITEMS.register("crude_soul",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CRUDE_SOUL2 = ITEMS.register("crude_soul2",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STRAWBERRY = ITEMS.register("strawberry",
            () -> new Item(new Item.Properties().food(ModFoods.STRAWBERRY)));
    public static final RegistryObject<Item> PINE_CONE = ITEMS.register("pine_cone",
            () -> new FuelItem(new Item.Properties(), 400));
    public static final RegistryObject<Item> METAL_DETECTOR = ITEMS.register("metal_detector",
            () -> new MetalDetectorItem(new Item.Properties().durability(100)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
