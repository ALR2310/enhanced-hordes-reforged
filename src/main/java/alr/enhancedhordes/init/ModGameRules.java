package alr.enhancedhordes.init;

import net.minecraft.world.level.GameRules;

public class ModGameRules {
    public static final GameRules.Key<GameRules.BooleanValue> HORDESTACKING =
        GameRules.register("hordeStacking", GameRules.Category.MOBS, GameRules.BooleanValue.create(true));

    public static final GameRules.Key<GameRules.BooleanValue> HORDEMULTIPLYING =
        GameRules.register("hordeMultiplying", GameRules.Category.MOBS, GameRules.BooleanValue.create(true));

    public static final GameRules.Key<GameRules.IntegerValue> IRONGOLEMREGENPOWER =
        GameRules.register("ironGolemRegenPower", GameRules.Category.MOBS, GameRules.IntegerValue.create(4));

    public static void init() {
        // Trigger class loading so game rules are registered on startup
    }
}
