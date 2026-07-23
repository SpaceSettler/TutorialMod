package net.Devon.tutorialmod.event;


import net.Devon.tutorialmod.TutorialMod;
import net.Devon.tutorialmod.entity.ModEntities;
import net.Devon.tutorialmod.entity.custom.BereftSoulEntity;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TutorialMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEventBusEvents {
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.BEREFT_SOUL.get(), BereftSoulEntity.createAttributes().build());
    }
}
