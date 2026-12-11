package torcherino.mixin;

import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.core.WritableRegistry;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ParticleResources.class)
public interface ParticleResourcesAccessor {
    @Invoker("register")
    static <T extends ParticleOptions> void callRegister(
            WritableRegistry<ParticleProvider<?>> registry,
            ParticleType<T> type,
            ParticleResources.SpriteParticleRegistration<T> provider
    ) {
        throw new AssertionError();
    }
}
