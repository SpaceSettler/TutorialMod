package net.Devon.tutorialmod.event;

import net.Devon.tutorialmod.TutorialMod;
import net.Devon.tutorialmod.entity.client.BereftSoulModel;
import net.Devon.tutorialmod.entity.client.ModModelLayers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TutorialMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModEventBusClientEvents {
    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModModelLayers.BEREFT_SOUL_LAYER, BereftSoulModel::createBodyLayer);
    }

}
