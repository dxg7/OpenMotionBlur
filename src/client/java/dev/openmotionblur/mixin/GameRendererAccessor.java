package dev.openmotionblur.mixin;

import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(GameRenderer.class)
public interface GameRendererAccessor {
	@Accessor("postEffectId")
	void setPostEffectId(Identifier id);

	@Accessor("effectActive")
	void setEffectActive(boolean active);
}
