package alr.enhancedhordes.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.effect.MobEffectInstance;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

import alr.enhancedhordes.enhancedhordes;
import alr.enhancedhordes.init.ModMobEffects;

import javax.annotation.Nullable;

@EventBusSubscriber(modid = enhancedhordes.MODID)
public class IronGolemHealCooldownProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof IronGolem)) return;
        execute(event, event.getEntity());
    }

    public static void execute(Entity entity) {
        execute(null, entity);
    }

    private static void execute(@Nullable Event event, Entity entity) {
        if (entity == null)
            return;
        if (entity instanceof IronGolem) {
            if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
                _entity.addEffect(new MobEffectInstance(ModMobEffects.THINKING, 160, 0, false, false));
        }
    }
}
