package alr.enhancedhordes.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.WitherSkeleton;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

import alr.enhancedhordes.enhancedhordes;
import alr.enhancedhordes.init.ModMobEffects;

import javax.annotation.Nullable;

@EventBusSubscriber(modid = enhancedhordes.MODID)
public class IntelligentDashAwayProcedure {
    private static final TagKey<EntityType<?>> INTELLIGENT_TEAMS_TAG =
        TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(enhancedhordes.MODID, "intelligent_teams"));

    @SubscribeEvent
    public static void onEntityAttacked(LivingIncomingDamageEvent event) {
        Entity sourceentity = event.getSource().getEntity();
        if (sourceentity == null || !sourceentity.getType().is(INTELLIGENT_TEAMS_TAG)) return;
        Entity entity = event.getEntity();
        execute(event, entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity, sourceentity);
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
        execute(null, world, x, y, z, entity, sourceentity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
        if (entity == null || sourceentity == null)
            return;
        if (sourceentity.getType().is(TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(enhancedhordes.MODID, "intelligent_teams")))
                && entity.getType().is(TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(enhancedhordes.MODID, "intelligent_teams")))) {
            if (event instanceof LivingIncomingDamageEvent e) {
                e.setCanceled(true);
            }
        }
        if (sourceentity.getType().is(TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(enhancedhordes.MODID, "intelligent_teams")))) {
            if (!(sourceentity instanceof WitherSkeleton)) {
                if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Blocks.AIR.asItem()) {
                    if (sourceentity instanceof LivingEntity _entity) {
                        ItemStack _setstack = new ItemStack(Items.BOW).copy();
                        _setstack.setCount(1);
                        _entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
                        if (_entity instanceof Player _player)
                            _player.getInventory().setChanged();
                    }
                    if (world instanceof Level _level) {
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing(x, y, z),
                                BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.fromNamespaceAndPath("minecraft", "item.crossbow.loading_end")),
                                SoundSource.HOSTILE, 0.5f, 1);
                        } else {
                            _level.playLocalSound(x, y, z,
                                BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.fromNamespaceAndPath("minecraft", "item.crossbow.loading_end")),
                                SoundSource.HOSTILE, 0.5f, 1, false);
                        }
                    }
                    if (sourceentity instanceof LivingEntity _entity)
                        _entity.swing(InteractionHand.MAIN_HAND, true);
                    sourceentity.setDeltaMovement(new Vec3(
                        ((sourceentity.getDeltaMovement().x() + Mth.nextDouble(sourceentity.getRandom(), -0.5, 0.5)) * (-1) * 2),
                        (sourceentity.getDeltaMovement().y() + 0.4),
                        ((sourceentity.getDeltaMovement().z() + Mth.nextDouble(sourceentity.getRandom(), -0.5, 0.5)) * (-1) * 2)));
                    if (world instanceof ServerLevel _level)
                        _level.sendParticles(ParticleTypes.CLOUD, (sourceentity.getX() + 0.5), sourceentity.getY(), (sourceentity.getZ() + 0.5), 10, 0.5, 1, 0.5, 0.1);
                    if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
                        _entity.addEffect(new MobEffectInstance(ModMobEffects.THINKING, 50, 1, false, false));
                }
            }
        }
    }
}
