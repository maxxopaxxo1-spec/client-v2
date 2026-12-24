package nimbus;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.entity.EquipmentSlot;
import org.lwjgl.glfw.GLFW;

public class Hud {
    static final Deque<Long> clicks = new ArrayDeque<>();
    static boolean wasDown;
    static int y;

    static void line(GuiGraphics g, String s) {
        var f = Minecraft.getInstance().font;
        g.fill(4, y, 10 + f.width(s), y + 12, 0xAA10141F);
        g.drawString(f, s, 7, y + 2, 0xFFFFFFFF);
        y += 13;
    }

    static void render(GuiGraphics g, DeltaTracker d) {
        Minecraft mc = Minecraft.getInstance();
        var p = mc.player;
        if (p == null || mc.options.hideGui) return;
        y = 4;
        long now = System.currentTimeMillis();
        boolean down = GLFW.glfwGetMouseButton(mc.getWindow().handle(), 0) == GLFW.GLFW_PRESS;
        if (down && !wasDown && mc.screen == null) clicks.add(now);
        wasDown = down;
        while (!clicks.isEmpty() && now - clicks.peek() > 1000) clicks.poll();

        if (Nimbus.on("FPS counter")) line(g, mc.getFps() + " FPS");
        if (Nimbus.on("Clicks per second")) line(g, clicks.size() + " CPS");
        if (Nimbus.on("Coordinates")) line(g, "XYZ " + p.getBlockX() + " " + p.getBlockY() + " " + p.getBlockZ());
        if (Nimbus.on("Direction")) line(g, "Facing " + p.getDirection().getName());
        if (Nimbus.on("Biome")) line(g, mc.level.getBiome(p.blockPosition()).unwrapKey().map(k -> k.identifier().getPath()).orElse("?"));
        if (Nimbus.on("Speed")) line(g, String.format("%.1f b/s", Math.hypot(p.getX() - p.xo, p.getZ() - p.zo) * 20));
        if (Nimbus.on("Clock")) line(g, LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")));
        if (Nimbus.on("Memory")) { var r = Runtime.getRuntime(); line(g, ((r.totalMemory() - r.freeMemory()) >> 20) + " / " + (r.maxMemory() >> 20) + " MB"); }
        if (Nimbus.on("Ping")) { var i = mc.getConnection().getPlayerInfo(p.getUUID()); if (i != null) line(g, i.getLatency() + " ms"); }
        if (Nimbus.on("Server info")) line(g, mc.getCurrentServer() == null ? "Singleplayer" : mc.getCurrentServer().ip);
        if (Nimbus.on("Keystrokes")) {
            var o = mc.options; StringBuilder s = new StringBuilder("Keys:");
            if (o.keyUp.isDown()) s.append(" W"); if (o.keyLeft.isDown()) s.append(" A");
            if (o.keyDown.isDown()) s.append(" S"); if (o.keyRight.isDown()) s.append(" D");
            if (o.keyJump.isDown()) s.append(" SPACE");
            line(g, s.toString());
        }
        if (Nimbus.on("Potion status")) for (var e : p.getActiveEffects())
            line(g, e.getEffect().value().getDisplayName().getString() + " " + MobEffectUtil.formatDuration(e, 1f, 20f).getString());
        if (Nimbus.on("Armor status")) {
            int x = 4;
            for (var slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
                var s = p.getItemBySlot(slot);
                g.renderItem(s, x, y); g.renderItemDecorations(mc.font, s, x, y); x += 18;
            }
        }
    }
}
