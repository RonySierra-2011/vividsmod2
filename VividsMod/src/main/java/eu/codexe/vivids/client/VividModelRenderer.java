package eu.codexe.vivids.client;

import eu.codexe.vivids.entity.VividEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public final class VividModelRenderer extends MobRenderer<VividEntity, VividModel<VividEntity>> {
    public VividModelRenderer(EntityRendererProvider.Context context) {
        super(context, new VividModel<>(context.bakeLayer(VividModelLayers.VIVID)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(VividEntity entity) {
        return VividResources.vividTexture(entity.isBaby());
    }
}