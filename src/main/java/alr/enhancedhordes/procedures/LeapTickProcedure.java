package alr.enhancedhordes.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

import alr.enhancedhordes.enhancedhordes;
import alr.enhancedhordes.init.ModMobEffects;

import javax.annotation.Nullable;
import java.util.Comparator;
import java.util.List;

@EventBusSubscriber(modid = enhancedhordes.MODID)
public class LeapTickProcedure {
    private static final TagKey<EntityType<?>> LEAPING_MOBS_TAG =
        TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(enhancedhordes.MODID, "leaping_mobs"));

    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Pre event) {
        Entity entity = event.getEntity();
        if (!entity.getType().is(LEAPING_MOBS_TAG)) return;
        execute(event, entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null)
            return;
        if (entity.getType().is(TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(enhancedhordes.MODID, "leaping_mobs")))) {
            if (!(entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(MobEffects.JUMP))
                    && !((entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null) == null)
                    && !(entity instanceof LivingEntity _livEnt4 && _livEnt4.hasEffect(ModMobEffects.THINKING))) {
                final Vec3 _center = new Vec3(x, (y + 2.5), z);
                List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(3.5 / 2d), e -> true)
                    .stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
                for (Entity entityiterator : _entfound) {
                    if ((entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null) == entityiterator
                            && entityiterator.getY() > entity.getY() + 2) {
                        if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
                            _entity.addEffect(new MobEffectInstance(MobEffects.JUMP, 60, 1, false, false));
                        entity.setDeltaMovement(new Vec3(entity.getDeltaMovement().x(), entity.getDeltaMovement().y() + 0.8, entity.getDeltaMovement().z()));
                        if (world instanceof ServerLevel _level)
                            _level.sendParticles(ParticleTypes.CLOUD, (x + 0.5), y, (z + 0.5), 10, 0.2, 0, 0.2, 0.05);
                        if (world instanceof Level _level) {
                            if (!_level.isClientSide()) {
                                _level.playSound(null, BlockPos.containing(x, y, z),
                                    BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.fromNamespaceAndPath("minecraft", "entity.goat.long_jump")),
                                    SoundSource.HOSTILE, 0.5f, 1);
                            } else {
                                _level.playLocalSound(x, y, z,
                                    BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.fromNamespaceAndPath("minecraft", "entity.goat.long_jump")),
                                    SoundSource.HOSTILE, 0.5f, 1, false);
                            }
                        }
                        if (entity instanceof LivingEntity _entity)
                            _entity.swing(InteractionHand.MAIN_HAND, true);
                        break;
                    }
                }
            }
        }
    }
}
