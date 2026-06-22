package alr.enhancedhordes.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class EnhancedHordesConfig {

    public static final ModConfigSpec.BooleanValue HORDE_STACKING;
    public static final ModConfigSpec.BooleanValue HORDE_MULTIPLYING;
    public static final ModConfigSpec.IntValue IRON_GOLEM_REGEN_POWER;

    public static final ModConfigSpec SPEC;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.comment("Horde Settings").push("hordes");

        HORDE_STACKING = builder
            .comment("When enabled, horde mobs will stack (climb) on top of each other.")
            .define("hordeStacking", true);

        HORDE_MULTIPLYING = builder
            .comment("When enabled, grave robber zombies (Zombie, Husk, Drowned) can dig new zombies up from the ground.")
            .define("hordeMultiplying", true);

        builder.pop();

        builder.comment("Iron Golem Settings").push("ironGolem");

        IRON_GOLEM_REGEN_POWER = builder
            .comment("Amplifier of the Regeneration effect given to idle Iron Golems (no target). Set to 0 to disable.")
            .defineInRange("regenPower", 4, 0, 100);

        builder.pop();

        SPEC = builder.build();
    }
}
