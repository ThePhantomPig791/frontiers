package net.phantompig.frontiers;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.phantompig.frontiers.ability.FrontiersAbilitySerializers;
import net.phantompig.frontiers.command.FrontiersCommand;
import net.phantompig.frontiers.entity.FrontiersEntityDataTypes;
import net.phantompig.frontiers.item.FrontiersItems;
import net.phantompig.frontiers.logic.value.FrontiersValueSerializers;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;

@Mod(Frontiers.MOD_ID)
public class Frontiers {
    public static final String MOD_ID = "frontiers";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Frontiers(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);

        FrontiersItems.init(modEventBus);
        FrontiersAbilitySerializers.init(modEventBus);
        FrontiersEntityDataTypes.init(modEventBus);
        FrontiersValueSerializers.init(modEventBus);

        NeoForge.EVENT_BUS.register(Frontiers.class);

        LOGGER.info("Frontiers initialized!");
    }

    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event) {
        FrontiersCommand.register(event.getDispatcher(), event.getBuildContext());
    }



    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
