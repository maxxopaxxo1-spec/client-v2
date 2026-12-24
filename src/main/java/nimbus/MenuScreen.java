package nimbus;
import java.util.*;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class MenuScreen extends Screen {
    String cat = "Visual"; int scroll, x, y, w, h; EditBox search;
    MenuScreen() { super(Component.literal("Nimbus")); }

    protected void init() {
        w = Math.min(440, width - 20); h = Math.min(250, height - 20); x = (width - w) / 2; y = (height - h) / 2;
        search = addRenderableWidget(new EditBox(font, x + 8, y + 28, 94, 16, Component.literal("Search")));
        search.setHint(Component.literal("Search..."));
        search.setResponder(s -> scroll = 0);
    }
    List<String> shown() {
        String q = search.getValue().toLowerCase();
        return Arrays.stream(Modules.ALL.get(cat)).filter(n -> n.toLowerCase().contains(q))
            .sorted(Comparator.comparing((String n) -> !Modules.READY.contains(n))).toList();
    }
    int rows() { return (h - 40) / 30; }

    public void renderBackground(GuiGraphics g, int mx, int my, float d) {}
    public void render(GuiGraphics g, int mx, int my, float d) {
        g.fill(x, y, x + w, y + h, 0xF5161B27);
        g.fill(x, y, x + 110, y + h, 0xFF1B2130);
        g.drawString(font, "NIMBUS", x + 10, y + 10, 0xFF6E8BFF);
        g.drawString(font, cat + " Modules", x + 120, y + 14, 0xFFFFFFFF);
        int cy = y + 52;
        for (String c : Modules.ALL.keySet()) {
            if (c.equals(cat)) g.fill(x + 6, cy, x + 104, cy + 20, 0xFF2B344B);
            g.drawString(font, c, x + 12, cy + 6, 0xFFE0E4F0);
            g.drawString(font, "" + Modules.ALL.get(c).length, x + 90, cy + 6, 0xFF737C93);
            cy += 22;
        }
        var list = shown();
        for (int i = 0; i < rows() && i + scroll < list.size(); i++) {
            String n = list.get(i + scroll); int ry = y + 34 + i * 30;
            boolean ready = Modules.READY.contains(n), on = Nimbus.on(n);
            g.fill(x + 118, ry, x + w - 8, ry + 26, 0xFF202737);
            g.drawString(font, n, x + 126, ry + 9, ready ? 0xFFFFFFFF : 0xFF69718A);
            if (ready) {
                g.fill(x + w - 40, ry + 8, x + w - 18, ry + 18, on ? 0xFF6E8BFF : 0xFF3A4256);
                int k = x + w - (on ? 28 : 40);
                g.fill(k, ry + 8, k + 10, ry + 18, 0xFFFFFFFF);
            } else g.drawString(font, "Soon", x + w - 40, ry + 9, 0xFF69718A);
        }
        super.render(g, mx, my, d);
    }
    public boolean mouseClicked(MouseButtonEvent e, boolean dbl) {
        double mx = e.x(), my = e.y(); int cy = y + 52;
        for (String c : Modules.ALL.keySet()) {
            if (mx >= x + 6 && mx < x + 104 && my >= cy && my < cy + 20) { cat = c; scroll = 0; return true; }
            cy += 22;
        }
        var list = shown();
        for (int i = 0; i < rows() && i + scroll < list.size(); i++) {
            int ry = y + 34 + i * 30; String n = list.get(i + scroll);
            if (mx >= x + 118 && mx < x + w - 8 && my >= ry && my < ry + 26 && Modules.READY.contains(n)) { Nimbus.toggle(n); return true; }
        }
        return super.mouseClicked(e, dbl);
    }
    public boolean mouseScrolled(double mx, double my, double sx, double sy) {
        scroll = Math.max(0, Math.min(shown().size() - rows(), scroll - (int) Math.signum(sy)));
        return true;
    }
    public boolean isPauseScreen() { return false; }
}
