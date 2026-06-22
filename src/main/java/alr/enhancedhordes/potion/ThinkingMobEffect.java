package alr.enhancedhordes.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class ThinkingMobEffect extends MobEffect {
    public ThinkingMobEffect() {
        super(MobEffectCategory.NEUTRAL, -13434727);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }
}
