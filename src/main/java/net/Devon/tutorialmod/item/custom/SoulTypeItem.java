package net.Devon.tutorialmod.item.custom;

import net.Devon.tutorialmod.item.ModItems;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SoulTypeItem extends Item {
    public SoulTypeItem(Properties pProperties) {
        super(pProperties);
    }


    @Override //Each SoulTypeItem checks to see if it is in the players main or offhand. If it is, applies effects based on which item.
    public void onInventoryTick(ItemStack stack, Level level, Player player, int slotIndex, int selectedIndex) {
        if (!level.isClientSide) {
            boolean holding = player.getMainHandItem() == stack || player.getOffhandItem() == stack;

            if (holding && stack.is(ModItems.IRON_WILL.get())) {
                player.addEffect(new MobEffectInstance(
                        MobEffects.DAMAGE_RESISTANCE,
                        20,
                        1,
                        false, false
                ));
            }
            if (holding && stack.is(ModItems.GOLD_SUPREMACY.get())) {
                player.addEffect(new MobEffectInstance(
                        MobEffects.DIG_SPEED,
                        20,
                        2,
                        false, false
                ));
            }
            if (holding && stack.is(ModItems.HUNTER_CLOAK.get())) {
                player.addEffect(new MobEffectInstance(
                        MobEffects.MOVEMENT_SPEED,
                        20,
                        1,
                        false, false
                ));
                player.addEffect(new MobEffectInstance(
                        MobEffects.INVISIBILITY,
                        20,
                        0,
                        false, false
                ));
                player.addEffect(new MobEffectInstance(
                        MobEffects.NIGHT_VISION,
                        20,
                        0,
                        false, false
                ));
                player.addEffect(new MobEffectInstance(
                        MobEffects.LUCK,
                        20,
                        1,
                        false, false
                ));
            }
            if (holding && stack.is(ModItems.STALWART_DEFENSE.get())) {
                player.addEffect(new MobEffectInstance(
                        MobEffects.DAMAGE_RESISTANCE,
                        20,
                        2,
                        false, false
                ));
                if (!player.hasEffect(MobEffects.ABSORPTION)){
                    player.addEffect(new MobEffectInstance(
                            MobEffects.ABSORPTION,
                            500,
                            2,
                            false, false
                    ));
                }

            }
            if (holding && stack.is(ModItems.FIRE_PROOF_ROCK.get())) {
                player.addEffect(new MobEffectInstance(
                        MobEffects.FIRE_RESISTANCE,
                        20,
                        0,
                        false, false
                ));
                player.addEffect(new MobEffectInstance(
                        MobEffects.DAMAGE_RESISTANCE,
                        20,
                        1,
                        false, false
                ));
                player.addEffect(new MobEffectInstance(
                        MobEffects.DAMAGE_BOOST,
                        20,
                        1,
                        false, false
                ));
                player.addEffect(new MobEffectInstance(
                        MobEffects.DIG_SPEED,
                        20,
                        0,
                        false, false
                ));
            }
            if (holding && stack.is(ModItems.PSEUDODEIFICATION.get())) {
                player.addEffect(new MobEffectInstance(
                        MobEffects.DAMAGE_RESISTANCE,
                        20,
                        3,
                        false, false
                ));
                player.addEffect(new MobEffectInstance(
                        MobEffects.DIG_SPEED,
                        20,
                        3,
                        false, false
                ));
                player.addEffect(new MobEffectInstance(
                        MobEffects.LUCK,
                        20,
                        2,
                        false, false
                ));
                player.addEffect(new MobEffectInstance(
                        MobEffects.DAMAGE_BOOST,
                        20,
                        3,
                        false, false
                ));
                player.addEffect(new MobEffectInstance(
                        MobEffects.NIGHT_VISION,
                        20,
                        0,
                        false, false
                ));
                player.addEffect(new MobEffectInstance(
                        MobEffects.FIRE_RESISTANCE,
                        20,
                        0,
                        false, false
                ));
                player.addEffect(new MobEffectInstance(
                        MobEffects.MOVEMENT_SPEED,
                        20,
                        2,
                        false, false
                ));
                player.addEffect(new MobEffectInstance(
                        MobEffects.ABSORPTION,
                        20,
                        0,
                        false, false
                ));
                if (!player.hasEffect(MobEffects.REGENERATION)) {
                    player.addEffect(new MobEffectInstance(
                            MobEffects.REGENERATION,
                            500,
                            2,
                            false, false
                    ));
                }
            }
        }
        super.onInventoryTick(stack, level, player, slotIndex, selectedIndex);
    }
}
