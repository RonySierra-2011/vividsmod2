package eu.codexe.vivids.client;

import eu.codexe.vivids.entity.VividKingEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public final class VividKingRenderer extends MobRenderer<VividKingEntity, VividModel<VividKingEntity>> {
    public VividKingRenderer(EntityRendererProvider.Context context) {
        super(context, new VividModel<>(context.bakeLayer(VividModelLayers.VIVID_KING)), 1.2f);
    }

    @Override
    public ResourceLocation getTextureLocation(VividKingEntity entity) {
        return VividResources.VIVID_KING_TEXTURE;
    }
}