package torcherino;


import net.minecraft.client.Minecraft;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;
import torcherino.client.ModItemBlockRenderTypes;
import torcherino.particle.TorcherinoParticleTypes;

import java.util.Objects;
import java.util.function.Supplier;

@EventBusSubscriber(modid = Torcherino.MOD_ID, value = Dist.CLIENT)
public class ClientHelper {
    @SubscribeEvent
    public static void onParticleFactoryRegistration(RegisterEvent event) {
        event.register(ClientRegistries.PARTICLE_PROVIDER, helper -> {
            registerSpriteSet(helper, TorcherinoParticleTypes.Normal_Torcherino_Flame.get(), FlameParticle.Provider::new);
            registerSpriteSet(helper, TorcherinoParticleTypes.Compressed_Torcherino_Flame.get(), FlameParticle.Provider::new);
            registerSpriteSet(helper, TorcherinoParticleTypes.Double_Compressed_Torcherino_Flame.get(), FlameParticle.Provider::new);
        });
    }

    private static <T extends ParticleOptions> void registerSpriteSet(
            RegisterEvent.RegisterHelper<ParticleProvider<?>> helper,
            ParticleType<T> type,
            ParticleResources.SpriteParticleRegistration<T> registration
    ) {
        helper.register(
                Objects.requireNonNull(BuiltInRegistries.PARTICLE_TYPE.getKey(type)),
                ParticleResources.instantiateSpriteParticleRegistration(type, registration)
        );
    }

    public static void registerCutout(Supplier<? extends Block> block){
        if (Minecraft.getInstance() == null) {
            return;
        }

        Minecraft.getInstance().submitAsync(() -> {
            ModItemBlockRenderTypes.setRenderLayer(block.get(), ChunkSectionLayer.CUTOUT);
        });
    }
}
