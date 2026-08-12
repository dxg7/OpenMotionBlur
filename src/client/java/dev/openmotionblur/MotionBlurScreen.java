package dev.openmotionblur;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MotionBlurScreen extends Screen {
	private static final int DEFAULT = 50;

	private final Screen parent;
	private int pending;
	private MotionBlurSlider slider;

	public MotionBlurScreen(Screen parent) {
		super(Component.literal("OMB"));
		this.parent = parent;
		this.pending = Cfg.getAmt();
	}

	@Override
	protected void init() {
		int width = 200;
		int cx = this.width / 2;
		int y = this.height / 2 - 30;

		this.slider = new MotionBlurSlider(cx - width / 2, y, width, 20,
				pending / 100.0, v -> pending = (int) Math.round(v * 100));
		addRenderableWidget(slider);

		addRenderableWidget(Button.builder(Component.translatable("openmotionblur.config.reset"), b -> {
			pending = DEFAULT;
			slider.setAmount(DEFAULT);
		}).bounds(cx - 75, y + 30, 150, 20).build());

		addRenderableWidget(Button.builder(Component.translatable("gui.done"), b -> onClose())
				.bounds(cx - 75, y + 60, 150, 20).build());
	}

	@Override
	public void onClose() {
		Cfg.setAmt(pending);
		this.minecraft.setScreenAndShow(parent);
	}
}
