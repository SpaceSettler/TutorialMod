package net.Devon.tutorialmod.entity;

import net.Devon.tutorialmod.TutorialMod;
import net.Devon.tutorialmod.entity.custom.BereftSoulEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, TutorialMod.MODID);

    public static final RegistryObject<EntityType<BereftSoulEntity>> BEREFT_SOUL =
            ENTITY_TYPES.register("bereft_soul", () -> EntityType.Builder.of(BereftSoulEntity::new, MobCategory.MONSTER)
                    .sized(1f, 1f).build("bereft_soul"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
