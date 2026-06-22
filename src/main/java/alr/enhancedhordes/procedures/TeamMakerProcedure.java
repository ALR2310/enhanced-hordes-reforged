package alr.enhancedhordes.procedures;

import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.LevelEvent;

import alr.enhancedhordes.enhancedhordes;

import javax.annotation.Nullable;

@EventBusSubscriber(modid = enhancedhordes.MODID)
public class TeamMakerProcedure {
    @SubscribeEvent
    public static void onWorldLoad(LevelEvent.Load event) {
        execute(event, event.getLevel());
    }

    public static void execute(LevelAccessor world) {
        execute(null, world);
    }

    private static void execute(@Nullable Event event, LevelAccessor world) {
        if (world instanceof ServerLevel _level) {
            _level.getServer().getCommands().performPrefixedCommand(
                new CommandSourceStack(CommandSource.NULL, new Vec3(0, 0, 0), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
                "team add intelligentmobs");
            _level.getServer().getCommands().performPrefixedCommand(
                new CommandSourceStack(CommandSource.NULL, new Vec3(0, 0, 0), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
                "team modify intelligentmobs friendlyFire false");
            _level.getServer().getCommands().performPrefixedCommand(
                new CommandSourceStack(CommandSource.NULL, new Vec3(0, 0, 0), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
                "team modify intelligentmobs nametagVisibility never");
            _level.getServer().getCommands().performPrefixedCommand(
                new CommandSourceStack(CommandSource.NULL, new Vec3(0, 0, 0), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
                "team modify intelligentmobs deathMessageVisibility never");
        }
    }
}
