package net.frog;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.network.ServerPlayerEntity;

public class HeartCommand {
    static void register(){
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(
                    CommandManager.literal("hearts")
                            .then(CommandManager.argument("player", EntityArgumentType.player())
                                    .then(CommandManager.argument("amount", IntegerArgumentType.integer())
                                            .executes(context -> {
                                                ServerPlayerEntity target = EntityArgumentType.getPlayer(context, "player");
                                                int amount = IntegerArgumentType.getInteger(context, "amount");
                                                var attr = target.getAttributeInstance(EntityAttributes.MAX_HEALTH);
                                                if (attr != null) {
                                                    attr.setBaseValue(amount*2);
                                                }

                                                return 1;
                                            })
                                    )
                            )
                            .then(CommandManager.literal("resetondeath")
                                    .then(CommandManager.argument("value", BoolArgumentType.bool())
                                            .executes(context -> {
                                                HeartHarvestConfig.resetHealthOnDeath = BoolArgumentType.getBool(context, "value");
                                                HeartHarvestConfig.save();
                                                return 1;
                                            })
                                    )
                            )
                            .then(CommandManager.literal("passivehearts")
                                    .then(CommandManager.argument("value", BoolArgumentType.bool())
                                            .executes(context -> {
                                                HeartHarvestConfig.passiveMobsGiveHearts = BoolArgumentType.getBool(context, "value");
                                                HeartHarvestConfig.save();
                                                return 1;
                                            })
                                    )
                            )
            );
        });
    }
}
