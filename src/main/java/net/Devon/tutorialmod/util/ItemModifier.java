package net.Devon.tutorialmod.util;

import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.Optional;

public record ItemModifier(double value, AttributeModifier.Operation operation, Optional<Attribute> attribute) {
// creates an accessible record called ItemModifier that can be used to separate attributes and custom effects
    public static ItemModifier attribute (Attribute attr, double value, AttributeModifier.Operation op) {
        return new ItemModifier(value, op, Optional.of(attr));
    }

    public static ItemModifier custom(double value) {
        return new ItemModifier(value, AttributeModifier.Operation.ADDITION, Optional.empty());
    }
}
