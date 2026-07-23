package net.Devon.tutorialmod.item;

import net.Devon.tutorialmod.TutorialMod;
import net.Devon.tutorialmod.entity.ModEntities;
import net.Devon.tutorialmod.item.custom.FuelItem;
import net.Devon.tutorialmod.item.custom.MetalDetectorItem;
import net.Devon.tutorialmod.item.custom.SoulTypeItem;
import net.Devon.tutorialmod.util.ItemModifier;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.*;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.Map;

public class ModItems { //Registers all modded items
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TutorialMod.MODID);

    public static final RegistryObject<Item> ESSENCE_OF_LIFE = ITEMS.register("essence_of_life",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> REFINED_LIFE_ESSENCE = ITEMS.register("refined_life_essence",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ARTIFICIAL_SOUL = ITEMS.register("artificial_soul",
            ()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> BREATH_OF_GOD = ITEMS.register("breath_of_god",
            ()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> LIFE_ALLOY = ITEMS.register("life_alloy",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> LIVING_SWORD = ITEMS.register("living_sword",
            () -> new SwordItem(ModToolTiers.LIVING, 3, -2.2f, new Item.Properties()));
    public static final RegistryObject<Item> LIVING_PICKAXE = ITEMS.register("living_pickaxe",
            () -> new PickaxeItem(ModToolTiers.LIVING, 1, -2.4f, new Item.Properties()));
    public static final RegistryObject<Item> LIVING_AXE = ITEMS.register("living_axe",
            () -> new AxeItem(ModToolTiers.LIVING, 7, -2.9f, new Item.Properties()));
    public static final RegistryObject<Item> LIVING_SHOVEL = ITEMS.register("living_shovel",
            () -> new ShovelItem(ModToolTiers.LIVING, 2, -2, new Item.Properties()));
    public static final RegistryObject<Item> LIVING_HOE = ITEMS.register("living_hoe",
            () -> new HoeItem(ModToolTiers.LIVING, -1, -1, new Item.Properties()));

    public static final RegistryObject<Item> LIVING_HELMET = ITEMS.register("living_helmet",
            () -> new ArmorItem(ModArmorMaterials.LIVING, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> LIVING_CHESTPLATE = ITEMS.register("living_chestplate",
            () -> new ArmorItem(ModArmorMaterials.LIVING, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> LIVING_LEGGINGS = ITEMS.register("living_leggings",
            () -> new ArmorItem(ModArmorMaterials.LIVING, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> LIVING_BOOTS = ITEMS.register("living_boots",
            () -> new ArmorItem(ModArmorMaterials.LIVING, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> BEREFT_SOUL_SPAWN_EGG = ITEMS.register("bereft_soul_spawn-egg",
            () -> new ForgeSpawnEggItem(ModEntities.BEREFT_SOUL, 5, 4, new Item.Properties()));

    public static final RegistryObject<Item> IRON_WILL = ITEMS.register("iron_will",
            () -> new SoulTypeItem(new Item.Properties().stacksTo(1),
                    "iron_will",
                    Map.of(
                            "armor", ItemModifier.attribute(Attributes.ARMOR, 4.0D, AttributeModifier.Operation.ADDITION),
                            "armor_toughness", ItemModifier.attribute(Attributes.ARMOR_TOUGHNESS, 1.0D, AttributeModifier.Operation.ADDITION)
                    ),
                    Map.of("armor", ItemModifier.attribute(Attributes.ARMOR, -4.0D, AttributeModifier.Operation.ADDITION))));
    public static final RegistryObject<Item> GOLD_SUPREMACY = ITEMS.register("gold_supremacy",
            () -> new SoulTypeItem(new Item.Properties().stacksTo(1),
                    "gold_supremacy",
                    Map.of(
                            "haste", ItemModifier.custom(2.0D)
                    ),
                    Map.of()));
    public static final RegistryObject<Item> HUNTER_CLOAK = ITEMS.register("hunter_cloak",
            () -> new SoulTypeItem(new Item.Properties().stacksTo(1),
                    "hunter_cloak",
                    Map.of(
                            "movement_speed", ItemModifier.attribute(Attributes.MOVEMENT_SPEED, 0.2D, AttributeModifier.Operation.MULTIPLY_TOTAL),
                            "luck", ItemModifier.attribute(Attributes.LUCK, 2.0D, AttributeModifier.Operation.ADDITION),
                            "night_vision", ItemModifier.custom(1.0D),
                            "invisibility", ItemModifier.custom(1.0D)
                    ),
                    Map.of()));
    public static final RegistryObject<Item> STALWART_DEFENSE = ITEMS.register("stalwart_defense",
            () -> new SoulTypeItem(new Item.Properties().stacksTo(1),
                    "stalwart_defense",
                    Map.of(
                            "armor", ItemModifier.attribute(Attributes.ARMOR, 6.0D, AttributeModifier.Operation.ADDITION),
                            "armor_toughness", ItemModifier.attribute(Attributes.ARMOR_TOUGHNESS, 2.0D, AttributeModifier.Operation.ADDITION),
                            "max_health", ItemModifier.attribute(Attributes.MAX_HEALTH, 8.0D, AttributeModifier.Operation.ADDITION),
                            "resistance", ItemModifier.custom(1.0D)
                    ),
                    Map.of()));
    public static final RegistryObject<Item> FIRE_PROOF_ROCK = ITEMS.register("fire_proof_rock",
            () -> new SoulTypeItem(new Item.Properties().stacksTo(1),
                    "fire_proof_rock",
                    Map.of(
                            "armor", ItemModifier.attribute(Attributes.ARMOR, 10.0D, AttributeModifier.Operation.ADDITION),
                            "armor_toughness", ItemModifier.attribute(Attributes.ARMOR_TOUGHNESS, 3.0D, AttributeModifier.Operation.ADDITION),
                            "attack_damage", ItemModifier.attribute(Attributes.ATTACK_DAMAGE, 4.0D, AttributeModifier.Operation.ADDITION),
                            "fire_resistance", ItemModifier.custom(1.0D),
                            "resistance", ItemModifier.custom(2.0D),
                            "attack_speed", ItemModifier.attribute(Attributes.ATTACK_SPEED, 0.3D, AttributeModifier.Operation.MULTIPLY_TOTAL)
                    ),
                    Map.of()));
    public static final RegistryObject<Item> PSEUDODEIFICATION = ITEMS.register("pseudodeification",
            () -> new SoulTypeItem(new Item.Properties().stacksTo(1),
                    "pseudodeification",
                    Map.of(
                            "armor", ItemModifier.attribute(Attributes.ARMOR, 20.0D, AttributeModifier.Operation.ADDITION),
                            "armor_toughness", ItemModifier.attribute(Attributes.ARMOR_TOUGHNESS, 5.0D, AttributeModifier.Operation.ADDITION),
                            "attack_damage", ItemModifier.attribute(Attributes.ATTACK_DAMAGE, 9.0D, AttributeModifier.Operation.ADDITION),
                            "max_health", ItemModifier.attribute(Attributes.MAX_HEALTH, 16.0D, AttributeModifier.Operation.ADDITION),
                            "damage_resistance", ItemModifier.custom(3.0D),
                            "haste", ItemModifier.custom(3.0D),
                            "attack_speed", ItemModifier.attribute(Attributes.ATTACK_SPEED, 0.6D, AttributeModifier.Operation.MULTIPLY_TOTAL)
                    ),
                    Map.of()));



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
