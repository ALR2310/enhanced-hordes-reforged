package alr.enhancedhordes.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

import alr.enhancedhordes.config.EnhancedHordesConfig;
import alr.enhancedhordes.enhancedhordes;
import alr.enhancedhordes.init.ModMobEffects;

import javax.annotation.Nullable;
import java.util.Comparator;
import java.util.List;

@EventBusSubscriber(modid = enhancedhordes.MODID)
public class HordeTickProcedure {

    private static final TagKey<EntityType<?>> HORDES_TAG =
        TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(enhancedhordes.MODID, "hordes"));
    private static final TagKey<EntityType<?>> GRAVE_ROBBERS_TAG =
        TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(enhancedhordes.MODID, "horde_grave_robbers"));
    private static final TagKey<Block> HIDDEN_ZOMBIE_BLOCKS_TAG =
        TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(enhancedhordes.MODID, "hidden_zombie_blocks"));
    private static final TagKey<Block> HORDE_BREAKABLE_TAG =
        TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(enhancedhordes.MODID, "horde_breakable"));

    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Pre event) {
        Entity entity = event.getEntity();
        if (!entity.getType().is(HORDES_TAG)) return;
        execute(event, entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null || !entity.getType().is(HORDES_TAG))
            return;
        boolean skipthistick = false;
        double rand = 0;
        double yit = 0;
        double myx = x;
        if (!(entity instanceof LivingEntity _livEnt1 && _livEnt1.isBaby())
                && entity.getType().is(GRAVE_ROBBERS_TAG)) {
            if ((world.getBlockState(BlockPos.containing(x, y - 1, z))).is(HIDDEN_ZOMBIE_BLOCKS_TAG)
                    && !((entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null) == null)
                    && EnhancedHordesConfig.HORDE_MULTIPLYING.get()) {
                if (entity instanceof LivingEntity _livEnt8 && _livEnt8.hasEffect(ModMobEffects.THINKING)) {
                    if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModMobEffects.THINKING) ? _livEnt.getEffect(ModMobEffects.THINKING).getDuration() : 0) % 20 == 0
                            && !((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModMobEffects.THINKING) ? _livEnt.getEffect(ModMobEffects.THINKING).getDuration() : 0) == 0)) {
                        if (entity instanceof LivingEntity _entity)
                            _entity.swing(InteractionHand.MAIN_HAND, true);
                        world.levelEvent(2001, BlockPos.containing(x, y - 1, z), Block.getId(world.getBlockState(BlockPos.containing(x, y - 1, z))));
                    }
                    if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModMobEffects.THINKING) ? _livEnt.getEffect(ModMobEffects.THINKING).getDuration() : 0) == 1) {
                        if (world instanceof ServerLevel _level) {
                            Entity entityToSpawn = EntityType.ZOMBIE.spawn(_level, BlockPos.containing(x, y - 1, z), MobSpawnType.MOB_SUMMONED);
                            if (entityToSpawn != null) {
                                entityToSpawn.setDeltaMovement(0, 0, 0);
                            }
                        }
                        if (world instanceof Level _level) {
                            if (!_level.isClientSide()) {
                                _level.playSound(null, BlockPos.containing(x, y, z),
                                    BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.fromNamespaceAndPath("minecraft", "entity.zombie.destroy_egg")),
                                    SoundSource.HOSTILE, 1, 1);
                            } else {
                                _level.playLocalSound(x, y, z,
                                    BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.fromNamespaceAndPath("minecraft", "entity.zombie.destroy_egg")),
                                    SoundSource.HOSTILE, 1, 1, false);
                            }
                        }
                    }
                    skipthistick = true;
                    entity.makeStuckInBlock(Blocks.AIR.defaultBlockState(), new Vec3(0.25, 0.05, 0.25));
                } else if (entity.getRandom().nextDouble() < 0.0008) {
                    if (entity instanceof LivingEntity _entity)
                        _entity.removeEffect(MobEffects.MOVEMENT_SPEED);
                    if (entity instanceof LivingEntity _entity)
                        _entity.removeEffect(ModMobEffects.THINKING);
                    if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
                        _entity.addEffect(new MobEffectInstance(ModMobEffects.THINKING, 200, 10, false, false));
                    skipthistick = true;
                }
            } else if (entity instanceof LivingEntity _livEnt21 && _livEnt21.hasEffect(ModMobEffects.THINKING)) {
                if (entity instanceof LivingEntity _entity)
                    _entity.removeEffect(ModMobEffects.THINKING);
            }
        }
        if (!skipthistick && EnhancedHordesConfig.HORDE_STACKING.get()) {
            final Vec3 _center = new Vec3(x, y, z);
            List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(0.45 / 2d), e -> true)
                .stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
            for (Entity entityiterator : _entfound) {
                if (!(myx == entityiterator.getX())) {
                    if (entityiterator.getType().is(HORDES_TAG)) {
                        rand = entity.getRandom().nextDouble();
                        if (rand > 0.16) {
                            rand = 0.16;
                        }
                        if (entity instanceof LivingEntity _livEnt26 && _livEnt26.isBaby()) {
                            entity.setDeltaMovement(new Vec3(
                                (entity.getDeltaMovement().x() + (rand / 20) * Mth.nextInt(entity.getRandom(), -1, 1)),
                                (rand * 2),
                                (entity.getDeltaMovement().z() + (rand / 20) * Mth.nextInt(entity.getRandom(), -1, 1))));
                            entity.fallDistance = 0;
                        } else {
                            entity.setDeltaMovement(new Vec3(
                                (entity.getDeltaMovement().x() + (rand / 20) * Mth.nextInt(entity.getRandom(), -1, 1)),
                                rand,
                                (entity.getDeltaMovement().z() + (rand / 20) * Mth.nextInt(entity.getRandom(), -1, 1))));
                            entity.fallDistance = 0;
                            if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
                                _entity.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 5, 0, false, false));
                        }
                        if (entity instanceof LivingEntity _entity)
                            _entity.swing(InteractionHand.MAIN_HAND, true);
                        if (entity.isOnFire()) {
                            entityiterator.igniteForSeconds(5f);
                            if (!(entity instanceof LivingEntity _livEnt43 && _livEnt43.hasEffect(MobEffects.MOVEMENT_SPEED))) {
                                if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
                                    _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, entity.getRemainingFireTicks(), 2, false, false));
                            }
                            if (!(entityiterator instanceof LivingEntity _livEnt46 && _livEnt46.hasEffect(MobEffects.MOVEMENT_SPEED))) {
                                if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
                                    _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 2, false, false));
                            }
                        }
                        if (world.getLevelData().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)) {
                            yit = -1;
                            for (int index0 = 0; index0 < 4; index0++) {
                                if ((world.getBlockState(BlockPos.containing(x, y + yit, z))).is(HORDE_BREAKABLE_TAG)) {
                                    BlockPos _pos = BlockPos.containing(x, y + yit, z);
                                    Block.dropResources(world.getBlockState(_pos), world, BlockPos.containing(x, y + yit, z), null);
                                    world.destroyBlock(_pos, false);
                                }
                                yit = yit + 1;
                            }
                        }
                    }
                }
            }
        }
    }
}
