package nimbus;
import com.mojang.blaze3d.platform.InputConstants;
import java.nio.file.*;
import java.util.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.*;
import org.lwjgl.glfw.GLFW;

public class Nimbus implements ClientModInitializer {
    static final Set<String> enabled = new HashSet<>();
    public static KeyMapping zoomKey;
    static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("nimbus.txt");
    public static boolean on(String n) { return enabled.contains(n); }

    public void onInitializeClient() {
        try { if (Files.exists(FILE)) enabled.addAll(Files.readAllLines(FILE)); } catch (Exception e) { e.printStackTrace(); }
        KeyMapping menu = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.nimbus.menu", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, KeyMapping.Category.MISC));
        zoomKey = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.nimbus.zoom", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_C, KeyMapping.Category.MISC));
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (menu.consumeClick()) mc.setScreen(new MenuScreen());
            if (mc.player == null) return;
            if (on("Always sprint")) mc.options.keySprint.setDown(true);
            if (on("Fullbright")) mc.player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, false, false, false));
        });
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("nimbus", "hud"), Hud::render);
    }

    static void toggle(String n) {
        boolean now = !enabled.remove(n);
        if (now) enabled.add(n);
        Minecraft mc = Minecraft.getInstance();
        switch (n) {
            case "Toggle sneak" -> mc.options.toggleCrouch().set(now);
            case "Static FOV" -> mc.options.fovEffectScale().set(now ? 0.0 : 1.0);
            case "Steady camera" -> mc.options.bobView().set(!now);
            case "Menu blur" -> mc.options.menuBackgroundBlurriness().set(now ? 10 : 5);
            case "Always sprint" -> { if (!now) mc.options.keySprint.setDown(false); }
            case "Fullbright" -> { if (!now && mc.player != null) mc.player.removeEffect(MobEffects.NIGHT_VISION); }
        }
        mc.options.save();
        try { Files.write(FILE, enabled); } catch (Exception e) { e.printStackTrace(); }
    }
}
