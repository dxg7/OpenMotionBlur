package dev.openmotionblur;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class Cfg {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("openmotionblur.json");

	private static int amt = 50;

	private Cfg() {
	}

	public static void load() {
		if (!Files.isRegularFile(FILE)) {
			save();
			return;
		}
		try {
			String raw = Files.readString(FILE);
			JsonObject o = GSON.fromJson(raw, JsonObject.class);
			if (o != null && o.has("amount")) {
				amt = clamp(o.get("amount").getAsInt());
			}
		} catch (Exception ignored) {
		}
	}

	public static void save() {
		JsonObject o = new JsonObject();
		o.addProperty("amount", amt);
		try {
			Files.createDirectories(FILE.getParent());
			Files.writeString(FILE, GSON.toJson(o));
		} catch (IOException ignored) {
		}
	}

	public static int getAmt() {
		return amt;
	}

	public static float getBlend() {
		int v = Math.min(amt, 99);
		return v / 100f;
	}

	public static void setAmt(int v) {
		amt = clamp(v);
		save();
	}

	private static int clamp(int v) {
		if (v < 0) return 0;
		if (v > 100) return 100;
		return v;
	}
}
