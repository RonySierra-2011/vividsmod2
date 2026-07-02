package eu.codexe.vivids.client;

import eu.codexe.vivids.entity.VivitoEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public final class VividBabyModelRenderer extends MobRenderer<VivitoEntity, VividModel<VivitoEntity>> {
    public VividBabyModelRenderer(EntityRendererProvider.Context context) {
        super(context, new VividModel<>(context.bakeLayer(VividModelLayers.VIVITO)), 0.45f);
    }

    @Override
    public ResourceLocation getTextureLocation(VivitoEntity entity) {
        return VividResources.VIVITO_TEXTURE;
    }
}