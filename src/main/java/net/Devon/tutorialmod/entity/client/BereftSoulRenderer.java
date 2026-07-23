package net.Devon.tutorialmod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.Devon.tutorialmod.TutorialMod;
import net.Devon.tutorialmod.entity.custom.BereftSoulEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class BereftSoulRenderer extends MobRenderer<BereftSoulEntity, BereftSoulModel<BereftSoulEntity>> {

    public BereftSoulRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new BereftSoulModel<>(pContext.bakeLayer(ModModelLayers.BEREFT_SOUL_LAYER)), 1f);

    }

    @Override
    public ResourceLocation getTextureLocation(BereftSoulEntity pEntity) {
        return new ResourceLocation(TutorialMod.MODID, "textures/entity/bereft_soul.png");
    }
}
