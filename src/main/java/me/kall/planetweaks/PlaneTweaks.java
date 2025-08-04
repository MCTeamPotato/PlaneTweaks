package me.kall.planetweaks;

import com.google.common.base.Predicates;
import com.google.common.collect.Lists;
import me.kall.planetweaks.api.IEntityType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.List;

@Mod(PlaneTweaks.MOD_ID)
public final class PlaneTweaks {
    public static final String MOD_ID = "planetweaks";

    public static final ModConfigSpec CONFIG;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> LIST;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        builder.push("PlaneTweaks");
        LIST = builder.defineList("List", Lists.newArrayList("simpleplanes"), Predicates.alwaysTrue());
        builder.pop();
        CONFIG = builder.build();
    }

    public PlaneTweaks(IEventBus modEventBus, Dist dist, ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, CONFIG);
        modEventBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(() -> BuiltInRegistries.ENTITY_TYPE.entrySet().forEach(entry -> ((IEntityType)entry.getValue()).planeTweaks$setListed(LIST.get().contains(entry.getKey().location().getNamespace())))));
    }
}
