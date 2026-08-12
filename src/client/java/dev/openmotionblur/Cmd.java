package dev.openmotionblur;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.network.chat.Component;

public final class Cmd {
	private Cmd() {
	}

	public static void reg() {
		ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> dispatcher.register(
				LiteralArgumentBuilder.<FabricClientCommandSource>literal("motionblur")
						.executes(ctx -> {
							ctx.getSource().sendFeedback(Component.literal(
									"motionblur: " + Cfg.getAmt() + "% — use /motionblur <0-100>"));
							return 1;
						})
						.then(RequiredArgumentBuilder.<FabricClientCommandSource, Integer>argument("amount",
								IntegerArgumentType.integer(0, 100))
								.executes(ctx -> {
									int v = IntegerArgumentType.getInteger(ctx, "amount");
									Cfg.setAmt(v);
									ctx.getSource().sendFeedback(Component.literal("OpenMotionBlur: " + v + "%"));
									return 1;
								}))));
	}
}
