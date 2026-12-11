package torcherino;

import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.core.WritableRegistry;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.registries.RegisterEvent;
import torcherino.client.ModItemBlockRenderTypes;
import torcherino.mixin.ParticleResourcesAccessor;
import torcherino.particle.TorcherinoParticleTypes;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Supplier;

@Mod.EventBusSubscriber(modid = Torcherino.MOD_ID, value = Dist.CLIENT)
public class ClientHelper {
    private static final List<Supplier<? extends Block>> CUTOUT_BLOCKS = new CopyOnWriteArrayList<>();

    @SubscribeEvent
    public static void onParticleFactoryRegistration(RegisterEvent event) {
        if (event.getRegistryKey().equals(ClientRegistries.PARTICLE_PROVIDER)
                && event.getVanillaRegistry() instanceof WritableRegistry<?> registry) {
            @SuppressWarnings("unchecked")
            WritableRegistry<ParticleProvider<?>> particleRegistry = (WritableRegistry<ParticleProvider<?>>) registry;
            registerSpriteSet(particleRegistry, TorcherinoParticleTypes.Normal_Torcherino_Flame.get(), FlameParticle.Provider::new);
            registerSpriteSet(particleRegistry, TorcherinoParticleTypes.Compressed_Torcherino_Flame.get(), FlameParticle.Provider::new);
            registerSpriteSet(particleRegistry, TorcherinoParticleTypes.Double_Compressed_Torcherino_Flame.get(), FlameParticle.Provider::new);
        }
    }

    private static <T extends ParticleOptions> void registerSpriteSet(
            WritableRegistry<ParticleProvider<?>> registry,
            ParticleType<T> type,
            ParticleResources.SpriteParticleRegistration<T> registration
    ) {
        ParticleResourcesAccessor.callRegister(registry, type, registration);
    }

    public static void registerCutout(Supplier<? extends Block> block) {
        CUTOUT_BLOCKS.add(block);
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            for (Supplier<? extends Block> block : CUTOUT_BLOCKS) {
                ModItemBlockRenderTypes.setRenderLayer(block.get(), ChunkSectionLayer.CUTOUT);
            }
        });
    }
}
