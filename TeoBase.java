package com.teowok.teobase;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class TeoBase implements ModInitializer {
    public static final String MOD_ID = "teobase";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final List<String> MODES = List.of(
        "Unstable SMP", "Lifesteal SMP", "Strength SMP",
        "Glitch SMP", "Bliss SMP", "Infuse SMP",
        "Level SMP", "Trim SMP", "Ranked SMP"
    );

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("tsmp")
                .executes(ctx -> {
                    ctx.getSource().sendFeedback(() -> Text.literal("✦ TEOBASE » SELECT YOUR SMP ✦")
                        .formatted(Formatting.LIGHT_PURPLE, Formatting.BOLD), false);
                    for (int i = 0; i < MODES.size(); i++) {
                        final int index = i;
                        ctx.getSource().sendFeedback(() -> Text.literal("  " + (index + 1) + ". " + MODES.get(index))
                            .formatted(Formatting.AQUA), false);
                    }
                    ctx.getSource().sendFeedback(() -> Text.literal("Commands: /tsmp mode <unstable|lifesteal|strength|glitch|bliss|infuse|level|trim|ranked>")
                        .formatted(Formatting.GRAY), false);
                    ctx.getSource().sendFeedback(() -> Text.literal(" /tsmp bots | /tsmp orbital | /tsmp arena")
                        .formatted(Formatting.LIGHT_PURPLE), false);
                    return 1;
                })
                .then(CommandManager.literal("mode")
                    .then(CommandManager.argument("name", StringArgumentType.word())
                        .suggests((ctx, builder) -> {
                            for (String mode : List.of("unstable","lifesteal","strength","glitch","bliss","infuse","level","trim","ranked")) builder.suggest(mode);
                            return builder.buildFuture();
                        })
                        .executes(ctx -> {
                            String mode = StringArgumentType.getString(ctx, "name");
                            ctx.getSource().sendFeedback(() -> Text.literal("TeoBase: режим " + mode + " выбран (ядро режима подключается следующим этапом).").formatted(Formatting.GREEN), false);
                            return 1;
                        })))
                .then(CommandManager.literal("bots").executes(ctx -> {
                    ctx.getSource().sendFeedback(() -> Text.literal("Боты: Wemmbu, Judelow и другие фанатские NPC — планируются для следующего этапа.").formatted(Formatting.YELLOW), false);
                    return 1;
                }))
                .then(CommandManager.literal("orbital").executes(ctx -> {
                    ctx.getSource().sendFeedback(() -> Text.literal("Orbital system: выбери цель через /tsmp orbital target <ник>.").formatted(Formatting.LIGHT_PURPLE), false);
                    return 1;
                }))
                .then(CommandManager.literal("arena").executes(ctx -> {
                    ctx.getSource().sendFeedback(() -> Text.literal("PvP Arena: Judelow boss encounter будет добавлен следующим этапом.").formatted(Formatting.RED), false);
                    return 1;
                }))
            );
        });
        LOGGER.info("TeoBase initialized");
    }
}
