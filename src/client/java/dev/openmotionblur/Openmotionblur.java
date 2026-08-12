package dev.openmotionblur;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class Openmotionblur implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		Cfg.load();
		Cmd.reg();
		ClientTickEvents.END_CLIENT_TICK.register(client -> GlBlur.tick());
	}
}
