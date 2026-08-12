package dev.openmotionblur;

import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.Component;

import java.util.function.DoubleConsumer;

public class MotionBlurSlider extends AbstractSliderButton {
	private final DoubleConsumer onApply;

	public MotionBlurSlider(int x, int y, int width, int height, double value, DoubleConsumer onApply) {
		super(x, y, width, height, Component.empty(), value);
		this.onApply = onApply;
		updateMessage();
	}

	public void setAmount(int amount) {
		setValue(amount / 100.0);
		updateMessage();
	}

	@Override
	protected void updateMessage() {
		setMessage(Component.translatable("openmotionblur.config.amount", Math.round(value * 100)));
	}

	@Override
	protected void applyValue() {
		onApply.accept(value);
	}
}
