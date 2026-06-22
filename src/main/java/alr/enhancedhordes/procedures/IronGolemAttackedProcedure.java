package alr.enhancedhordes.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.SpectralArrow;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

import alr.enhancedhordes.enhancedhordes;

import javax.annotation.Nullable;

@EventBusSubscriber(modid = enhancedhordes.MODID)
public class IronGolemAttackedProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof IronGolem)) return;
        execute(event, event.getEntity(), event.getSource().getDirectEntity());
    }

    public static void execute(Entity entity, Entity immediatesourceentity) {
        execute(null, entity, immediatesourceentity);
    }

    private static void execute(@Nullable Event event, Entity entity, Entity immediatesourceentity) {
        if (entity == null || immediatesourceentity == null)
            return;
        if (entity instanceof IronGolem) {
            if (immediatesourceentity instanceof Arrow || immediatesourceentity instanceof SpectralArrow) {
                if (Math.random() < 0.6) {
                    if (event instanceof LivingIncomingDamageEvent e) {
                        e.setCanceled(true);
                    }
                }
            }
        }
    }
}
