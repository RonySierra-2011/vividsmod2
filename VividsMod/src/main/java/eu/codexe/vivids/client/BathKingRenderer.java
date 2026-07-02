package eu.codexe.vivids.client;

import eu.codexe.vivids.entity.BathKingEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public final class BathKingRenderer extends MobRenderer<BathKingEntity, VividModel<BathKingEntity>> {
    public BathKingRenderer(EntityRendererProvider.Context context) {
        super(context, new VividModel<>(context.bakeLayer(VividModelLayers.BATH_KING)), 1.15f);
    }

    @Override
    public ResourceLocation getTextureLocation(BathKingEntity entity) {
        return VividResources.BATH_KING_TEXTURE;
    }
}