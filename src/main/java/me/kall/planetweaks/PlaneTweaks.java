package me.kall.planetweaks;

import com.google.common.base.Predicates;
import com.google.common.collect.Lists;
import me.kall.planetweaks.api.IEntityType;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.List;

@Mod(PlaneTweaks.MOD_ID)
public final class PlaneTweaks {
    public static final String MOD_ID = "planetweaks";

    public static final ForgeConfigSpec CONFIG;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> LIST;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        builder.push("PlaneTweaks");
        LIST = builder.defineList("List", Lists.newArrayList("simpleplanes"), Predicates.alwaysTrue());
        builder.pop();
        CONFIG = builder.build();
    }

    public PlaneTweaks() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, CONFIG);
        FMLJavaModLoadingContext.get().getModEventBus().addListener((FMLCommonSetupEvent event) -> event.enqueueWork(() -> ForgeRegistries.ENTITIES.getEntries().forEach(entry -> ((IEntityType)entry.getValue()).planeTweaks$setListed(LIST.get().contains(entry.getKey().location().getNamespace())))));
    }
}
