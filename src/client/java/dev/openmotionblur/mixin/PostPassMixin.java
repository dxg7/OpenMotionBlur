package dev.openmotionblur.mixin;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.openmotionblur.Cfg;
import dev.openmotionblur.GlBlur;
import net.minecraft.client.renderer.PostPass;
import org.lwjgl.system.MemoryStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;

@Mixin(PostPass.class)
public abstract class PostPassMixin {
	@Shadow
	@Final
	private Map<String, GpuBuffer> customUniforms;

	@Inject(method = "addToFrame", at = @At("HEAD"))
	private void refreshBlend(CallbackInfo ci) {
		if (!GlBlur.shouldRun() || !this.customUniforms.containsKey("BlurCfg")) {
			return;
		}
		float blend = Cfg.getBlend();
		if (blend == GlBlur.lastBlend) {
			return;
		}
		GlBlur.lastBlend = blend;
		GpuBuffer old = this.customUniforms.get("BlurCfg");
		try (MemoryStack stack = MemoryStack.stackPush()) {
			Std140Builder builder = Std140Builder.onStack(stack, 16);
			builder.putFloat(blend);
			GpuBuffer buf = RenderSystem.getDevice().createBuffer(
					() -> "openmotionblur blend",
					GpuBuffer.USAGE_UNIFORM,
					builder.get());
			this.customUniforms.put("BlurCfg", buf);
		}
		if (old != null) {
			old.close();
		}
	}
}
