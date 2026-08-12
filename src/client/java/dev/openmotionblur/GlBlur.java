package dev.openmotionblur;

import dev.openmotionblur.mixin.GameRendererAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.Identifier;

public final class GlBlur {
	public static final Identifier CHAIN_ID = Identifier.fromNamespaceAndPath("openmotionblur", "motion_blur");
	public static float lastBlend = -1f;

	private GlBlur() {
	}

	public static void tick() {
		Minecraft mc = Minecraft.getInstance();
		GameRenderer gr = mc.gameRenderer;
		if (!shouldRun()) {
			if (CHAIN_ID.equals(gr.currentPostEffect())) {
				gr.clearPostEffect();
			}
			lastBlend = -1f;
			return;
		}
		GameRendererAccessor access = (GameRendererAccessor) gr;
		access.setPostEffectId(CHAIN_ID);
		access.setEffectActive(true);
	}

	public static boolean shouldRun() {
		Minecraft mc = Minecraft.getInstance();
		return Cfg.getAmt() > 0 && inWorld() && mc.isWindowActive();
	}

	public static boolean inWorld() {
		Minecraft mc = Minecraft.getInstance();
		return mc.level != null && mc.player != null;
	}
}
