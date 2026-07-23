package net.Devon.tutorialmod.event;

import net.Devon.tutorialmod.TutorialMod;
import net.Devon.tutorialmod.entity.ModEntities;
import net.Devon.tutorialmod.entity.custom.BereftSoulEntity;
import net.Devon.tutorialmod.item.custom.SoulTypeItem;
import net.Devon.tutorialmod.util.ItemModifier;
import net.Devon.tutorialmod.util.ModCommonConfigs;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.*;

@Mod.EventBusSubscriber(modid = TutorialMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ModEventBusForgeEvents {
    private static final UUID HEALTH_MODIFIER_UUID = UUID.fromString("a1b2c3d4-e5f6-7a8b-9c0d-1e2f3a4b5c6d");
    private static final UUID SPEED_MODIFIER_UUID = UUID.fromString("f6e5d4c3-b2a1-0f9e-8d7c-6b5a4f3e2d1c");
    private static final UUID ATTACK_MODIFIER_UUID = UUID.fromString("f8e4d4c3-b2a1-0f9e-8d7c-2b5a4f3e1d1c");


    @SubscribeEvent
    public static void onPlayerTick(LivingEvent.LivingTickEvent event) {
            //checks for the items that give effects and then gives them to the player here.
        if (event.getEntity() instanceof Player player && !player.level().isClientSide) {
            ItemStack heldItem = player.getOffhandItem();

            if (heldItem.getItem() instanceof SoulTypeItem soulTypeItem) {
                removeEffects(player); //remove any lingering effects
                Map<String, ItemModifier> itemModifierMap = soulTypeItem.getConfigMap();

                for (Map.Entry<String, ItemModifier> entry : itemModifierMap.entrySet()) {
                    //Each soul item has a map appended to it that defines all the effects that it will apply
                    //this code runs through each and finds only the ones that apply effects, attributes are
                    //done elsewhere
                    String key = entry.getKey();
                    ItemModifier modifier = entry.getValue();
                    if (modifier.value() > 0 && !modifier.attribute().isPresent()) {
                        MobEffect vanillaEffect = ForgeRegistries.MOB_EFFECTS.getValue(new ResourceLocation("minecraft", key));

                        if (vanillaEffect != null && !player.hasEffect(vanillaEffect)) {
                            player.addEffect(new MobEffectInstance(
                                    vanillaEffect,
                                    -1,
                                    (int) modifier.value() - 1,
                                    true, false, false
                            ));
                        }
                    }
                }
                return;
            }
            removeEffects(player);
        }
    }

    public static void removeEffects(Player player) {
            //gathers all the effects on the player that have been added by soul items and gets rid of them
        List<MobEffect> effectsToRemove = new ArrayList<>();

        for (MobEffectInstance activeEffect : player.getActiveEffects()) {
            boolean isAmbient = activeEffect.isAmbient();
            boolean isHidden = !activeEffect.showIcon();
            boolean isInfinite = activeEffect.isInfiniteDuration();

            if (isAmbient && isHidden && isInfinite) {
                effectsToRemove.add(activeEffect.getEffect());
            }
        }

        for (MobEffect effect: effectsToRemove) {
            player.removeEffect(effect);
        }
    }



    @SubscribeEvent
    public static void onEntityJoin(EntityJoinLevelEvent event) {
        //Applies the config defined attributes to the bereft soul
        if (event.getLevel().isClientSide()) return;

        if (event.getEntity() instanceof BereftSoulEntity bereft_soul) {

            AttributeInstance healthAttr = bereft_soul.getAttribute(Attributes.MAX_HEALTH);
            if (healthAttr != null && !healthAttr.hasModifier(getHealthModifier())) {
                healthAttr.addTransientModifier(getHealthModifier());
                bereft_soul.setHealth(bereft_soul.getMaxHealth());
            }

            AttributeInstance speedAttr = bereft_soul.getAttribute(Attributes.MOVEMENT_SPEED);
            if (speedAttr != null && !speedAttr.hasModifier(getSpeedModifier())) {
                speedAttr.addTransientModifier(getSpeedModifier());
            }
            AttributeInstance attackAttr = bereft_soul.getAttribute(Attributes.ATTACK_DAMAGE);
            if (attackAttr != null && !attackAttr.hasModifier(getAttackModifier())) {
                attackAttr.addTransientModifier(getAttackModifier());
            }
        }
    }


    //helper functions to get and define attributes for the bereft soul
    private static AttributeModifier getHealthModifier() {
        return new AttributeModifier(
                HEALTH_MODIFIER_UUID,
                "Configured Health Bonus",
                ModCommonConfigs.ENEMY_HEALTH .get(),
                AttributeModifier.Operation.ADDITION
        );
    }

    private static AttributeModifier getSpeedModifier() {
        return new AttributeModifier(
                SPEED_MODIFIER_UUID,
                "Configured Speed Modifier",
                ModCommonConfigs.ENEMY_SPEED.get(),
                AttributeModifier.Operation.ADDITION
        );
    }
    private static AttributeModifier getAttackModifier() {
        return new AttributeModifier(
                ATTACK_MODIFIER_UUID,
                "Configured Attack Modifier",
                ModCommonConfigs.ENEMY_ATTACK.get(),
                AttributeModifier.Operation.ADDITION
        );
    }
}