package eu.codexe.vivids;

import eu.codexe.vivids.client.ClientSetup;
import eu.codexe.vivids.registry.BlockRegistry;
import eu.codexe.vivids.registry.EntityRegistry;
import eu.codexe.vivids.registry.ItemRegistry;
import eu.codexe.vivids.registry.ModCreativeTabs;
import eu.codexe.vivids.registry.ParticleRegistry;
import eu.codexe.vivids.registry.RecipeRegistry;
import eu.codexe.vivids.registry.SoundRegistry;
import eu.codexe.vivids.registry.StatusEffectRegistry;
import eu.codexe.vivids.world.dimension.BathDimension;
import eu.codexe.vivids.world.feature.ModPlacedFeatures;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.fml.config.ModConfig.Type;

import java.nio.file.Path;

@Mod(VividsMod.MOD_ID)
public final class VividsMod {
    public static final String MOD_ID = "vivids";
    public static final Path CONFIG_DIR = FMLPaths.CONFIGDIR.get().resolve("vividsmod");

    public VividsMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        MinecraftForge.EVENT_BUS.register(this);

        BlockRegistry.register(modBus);
        ItemRegistry.register(modBus);
        EntityRegistry.register(modBus);
        SoundRegistry.register(modBus);
        ParticleRegistry.register(modBus);
        StatusEffectRegistry.register(modBus);
        ModCreativeTabs.register(modBus);
        RecipeRegistry.register(modBus);
        ModPlacedFeatures.register(modBus);

        ModLoadingContext.get().registerConfig(Type.COMMON, ModConfigHolder.SPEC);
        ClientSetup.init(modBus);
        BathDimension.bootstrap();
    }
}