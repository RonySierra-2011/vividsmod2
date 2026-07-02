package eu.codexe.vivids.client;

import eu.codexe.vivids.entity.BathVividEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public final class VividBathModelRenderer extends MobRenderer<BathVividEntity, VividModel<BathVividEntity>> {
    public VividBathModelRenderer(EntityRendererProvider.Context context) {
        super(context, new VividModel<>(context.bakeLayer(VividModelLayers.BATH_VIVID)), 0.55f);
    }

    @Override
    public ResourceLocation getTextureLocation(BathVividEntity entity) {
        return VividResources.BATH_VIVID_TEXTURE;
    }
}