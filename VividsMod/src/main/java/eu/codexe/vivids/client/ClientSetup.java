package eu.codexe.vivids.client;

import eu.codexe.vivids.registry.EntityRegistry;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

public final class ClientSetup {
    private ClientSetup() {
    }

    public static void init(IEventBus modBus) {
        modBus.addListener(ClientSetup::onClientSetup);
    }

    private static void onClientSetup(final FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            EntityRenderers.register(EntityRegistry.VIVID_NORMAL.get(), VividModelRenderer::new);
            EntityRenderers.register(EntityRegistry.VIVITO.get(), VividBabyModelRenderer::new);
            EntityRenderers.register(EntityRegistry.VIVID_BATH.get(), VividBathModelRenderer::new);
            EntityRenderers.register(EntityRegistry.VIVID_KING.get(), VividKingRenderer::new);
            EntityRenderers.register(EntityRegistry.BATH_KING.get(), BathKingRenderer::new);
        });
    }
}