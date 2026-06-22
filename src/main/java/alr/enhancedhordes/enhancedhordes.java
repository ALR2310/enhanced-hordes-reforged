package alr.enhancedhordes;

import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;

import alr.enhancedhordes.config.EnhancedHordesConfig;
import alr.enhancedhordes.init.ModMobEffects;

@Mod(enhancedhordes.MODID)
public class enhancedhordes {
    public static final String MODID = "enhancedhordes";
    public static final Logger LOGGER = LogUtils.getLogger();

    public enhancedhordes(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, EnhancedHordesConfig.SPEC);
        ModMobEffects.REGISTRY.register(modEventBus);
    }
}
