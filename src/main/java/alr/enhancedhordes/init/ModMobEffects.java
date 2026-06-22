package alr.enhancedhordes.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import alr.enhancedhordes.enhancedhordes;
import alr.enhancedhordes.potion.ThinkingMobEffect;

public class ModMobEffects {
    public static final DeferredRegister<MobEffect> REGISTRY =
        DeferredRegister.create(Registries.MOB_EFFECT, enhancedhordes.MODID);

    public static final DeferredHolder<MobEffect, ThinkingMobEffect> THINKING =
        REGISTRY.register("thinking", ThinkingMobEffect::new);
}
