package net.Devon.tutorialmod.item.custom;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.Devon.tutorialmod.util.ItemModifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.UUID;

public class SoulTypeItem extends Item {

    //baseModifiers is the attributes that will be added to the player, effects are done elsewhere
    //configMap and bonusMap hold all the stats to change on the player, bonusMap only on met conditions
    private final Multimap<Attribute, AttributeModifier> baseModifiers;
    private final Map<String, ItemModifier> configMap;
    private final Map<String, ItemModifier> bonusMap;

    public SoulTypeItem(Properties pProperties, String name, Map<String, ItemModifier> configMap, Map<String, ItemModifier> bonusMap) {
        super(pProperties);
        this.configMap = configMap;
        this.bonusMap = bonusMap;

        //create an immutable map for the effects so that it doesn't change somehow
        ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();

        for (Map.Entry<String, ItemModifier> entry : configMap.entrySet()) {
            //for each attribute to change grab it and then collect corresponding attribute on player
            //stuff into immutable map in end by way of the builder
            String key = entry.getKey();
            ItemModifier modifier = entry.getValue();

            if (modifier.value() == 0) continue;

            if (modifier.attribute().isPresent()) {
                Attribute targetAttribute = modifier.attribute().get();

                //each one has to have a unique identifier, doesn't matter what it is, it just needs to be unique
                UUID UNIQUE_UUID = UUID.nameUUIDFromBytes((name + "_base_" + key).getBytes(StandardCharsets.UTF_8));

                AttributeModifier vanillaModifier = new AttributeModifier(
                        UNIQUE_UUID,
                        "Mod item stat boost: " + key,
                        modifier.value(),
                        modifier.operation()
                );
                builder.put(targetAttribute, vanillaModifier);
            }
        }

        this.baseModifiers = builder.build();
    }

    public Map<String, ItemModifier> getConfigMap() {
        return this.configMap;
    }
    //exposes the map to be used in getting the effects

    @Override
    public Multimap<Attribute, AttributeModifier> getAttributeModifiers(EquipmentSlot slot, ItemStack stack) {

        if (slot == EquipmentSlot.OFFHAND) {
            //if the soul item is in the offhand apply the effects, and attributes
            return this.baseModifiers;
        }

        //make sure to return an empty map if no soul item, otherwise it will persist effects
        return ImmutableMultimap.of();
    }
}
