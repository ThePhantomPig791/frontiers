package net.phantompig.frontiers.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.Permissions;
import net.phantompig.frontiers.entity.FrontiersPlayerData;
import net.phantompig.frontiers.power.FrontiersPowers;

public class FrontiersCommand {
    public static final PermissionCheck PERMISSION_CHECK;
    private static final SuggestionProvider<CommandSourceStack> SUGGEST_ALL_POWERS;

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext commandContext) {
        dispatcher.register(Commands.literal("frontiers").requires(Commands.hasPermission(PERMISSION_CHECK))
                .then(Commands.argument("entity", EntityArgument.entity())
                        .then(Commands.literal("power_mastery")
                                .then(Commands.argument("power", StringArgumentType.word())
                                        .suggests(SUGGEST_ALL_POWERS)
                                        .then(Commands.literal("query")
                                                .executes(context -> {
                                                    var source = context.getSource();
                                                    var entity = EntityArgument.getPlayer(context, "entity");
                                                    var power = StringArgumentType.getString(context, "power");

                                                    int mastery = (int) (100 * FrontiersPlayerData.get(entity).getMastery(power));
                                                    source.sendSuccess(() -> Component.translatable("commands.frontiers.power_mastery.query", entity.getDisplayName(), mastery, power), true);

                                                    return mastery;
                                                })
                                        )
                                        .then(Commands.literal("set")
                                                .then(Commands.argument("value", FloatArgumentType.floatArg(0, 1))
                                                        .executes(context -> {
                                                            var source = context.getSource();
                                                            var entity = EntityArgument.getPlayer(context, "entity");
                                                            var power = StringArgumentType.getString(context, "power");
                                                            var value = FloatArgumentType.getFloat(context, "value");

                                                            int old = (int) (100 * FrontiersPlayerData.get(entity).getConcentration(power));
                                                            FrontiersPlayerData.get(entity).powerMastery.put(power, value);
                                                            source.sendSuccess(() -> Component.translatable("commands.frontiers.power_mastery.set", entity.getDisplayName(), power, (int) (value * 100), old), true);

                                                            return old != value ? 1 : 0;
                                                        })
                                                )
                                        )
                                )
                        )
                )
        );
    }

    static {
        PERMISSION_CHECK = new PermissionCheck.Require(Permissions.COMMANDS_GAMEMASTER);
        SUGGEST_ALL_POWERS = (context, builder) -> SharedSuggestionProvider.suggest(FrontiersPowers.powers, builder);
    }
}
