package dev.lootmanager.command;

import com.mojang.brigadier.CommandDispatcher;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class LootManagerCommands {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
            Commands.literal("lootmanager").executes(ctx -> {
                ctx.getSource().sendSuccess(() -> Component.literal("LootManager is working!"), false);
                return 1;
            })
        );
    }
}
