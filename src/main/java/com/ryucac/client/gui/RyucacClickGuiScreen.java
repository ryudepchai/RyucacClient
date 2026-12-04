package com.ryucac.client.gui;

import com.ryucac.client.config.ConfigManager;
import com.ryucac.client.module.Category;
import com.ryucac.client.module.ClientModules;
import com.ryucac.client.module.Module;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Dropdown-style ClickGUI: one draggable panel per category.
 * Left-click a module to toggle it, left-drag a header to move a panel,
 * right-click a header to collapse / expand it. ESC closes the screen.
 */
public final class RyucacClickGuiScreen extends Screen {
    private static final int PANEL_W = 118;
    private static final int HEADER_H = 20;
    private static final int ROW_H = 17;
    private static final int GAP = 10;

    private static final int ACCENT = 0xFFB56CFF;
    private static final int HEADER_BG = 0xF01B1030;
    private static final int ROW_OFF = 0xE0141022;
    private static final int ROW_ON = 0xE03A2452;
    private static final int ROW_HOVER = 0x30FFFFFF;
    private static final int TEXT = 0xFFFFFFFF;
    private static final int TEXT_DIM = 0xFFAAA0B4;

    /** Panel positions are kept for the whole play session. */
    private static final Map<Category, PanelState> STATE = new EnumMap<>(Category.class);

    private PanelState dragging;

    public RyucacClickGuiScreen() {
        super(Text.literal("Ryucac Client"));
    }

    @Override
    protected void init() {
        Category[] categories = Category.values();
        int total = categories.length * PANEL_W + (categories.length - 1) * GAP;
        int startX = (width - total) / 2;
        for (int i = 0; i < categories.length; i++) {
            final int x = startX + i * (PANEL_W + GAP);
            STATE.computeIfAbsent(categories[i], c -> new PanelState(x, 40));
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.fill(0, 0, width, height, 0x66060010);

        Module hovered = null;
        for (Category category : Category.values()) {
            PanelState panel = STATE.get(category);
            if (panel == null) continue;

            // Header
            context.fill(panel.x, panel.y, panel.x + PANEL_W, panel.y + HEADER_H, HEADER_BG);
            context.fill(panel.x, panel.y + HEADER_H - 2, panel.x + PANEL_W, panel.y + HEADER_H, ACCENT);
            context.drawTextWithShadow(textRenderer, Text.literal(category.displayName().toUpperCase()),
                    panel.x + 8, panel.y + 6, TEXT);
            context.drawTextWithShadow(textRenderer, Text.literal(panel.open ? "-" : "+"),
                    panel.x + PANEL_W - 12, panel.y + 6, TEXT_DIM);

            if (!panel.open) continue;

            // Module rows
            List<Module> modules = ClientModules.inCategory(category);
            int y = panel.y + HEADER_H;
            for (Module module : modules) {
                boolean over = inside(mouseX, mouseY, panel.x, y, panel.x + PANEL_W, y + ROW_H);
                context.fill(panel.x, y, panel.x + PANEL_W, y + ROW_H, module.isEnabled() ? ROW_ON : ROW_OFF);
                if (over) {
                    context.fill(panel.x, y, panel.x + PANEL_W, y + ROW_H, ROW_HOVER);
                    hovered = module;
                }
                if (module.isEnabled()) context.fill(panel.x, y, panel.x + 2, y + ROW_H, ACCENT);
                context.drawTextWithShadow(textRenderer, Text.literal(module.name()),
                        panel.x + 8, y + 5, module.isEnabled() ? TEXT : TEXT_DIM);
                y += ROW_H;
            }
            // Bottom edge
            context.fill(panel.x, y, panel.x + PANEL_W, y + 1, ACCENT);
        }

        if (hovered != null) {
            String tip = hovered.description();
            int w = textRenderer.getWidth(tip);
            int tx = (width - w) / 2;
            int ty = height - 28;
            context.fill(tx - 6, ty - 4, tx + w + 6, ty + 13, 0xF0121020);
            context.fill(tx - 6, ty - 4, tx + w + 6, ty - 3, ACCENT);
            context.drawTextWithShadow(textRenderer, Text.literal(tip), tx, ty, TEXT);
        }

        context.drawTextWithShadow(textRenderer,
                Text.literal("Left-click: toggle  |  Drag header: move  |  Right-click header: collapse  |  ESC: close"),
                8, height - 12, 0xFF8E7D9D);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mx = click.x();
        double my = click.y();
        int button = click.button();

        for (Category category : Category.values()) {
            PanelState panel = STATE.get(category);
            if (panel == null) continue;

            if (inside(mx, my, panel.x, panel.y, panel.x + PANEL_W, panel.y + HEADER_H)) {
                if (button == 0) dragging = panel;
                else if (button == 1) panel.open = !panel.open;
                return true;
            }

            if (!panel.open) continue;
            int y = panel.y + HEADER_H;
            for (Module module : ClientModules.inCategory(category)) {
                if (button == 0 && inside(mx, my, panel.x, y, panel.x + PANEL_W, y + ROW_H)) {
                    module.toggle();
                    ConfigManager.save();
                    return true;
                }
                y += ROW_H;
            }
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        if (dragging != null && click.button() == 0) {
            dragging.x = clamp(dragging.x + (int) Math.round(offsetX), 0, Math.max(0, width - PANEL_W));
            dragging.y = clamp(dragging.y + (int) Math.round(offsetY), 0, Math.max(0, height - HEADER_H));
            return true;
        }
        return super.mouseDragged(click, offsetX, offsetY);
    }

    @Override
    public boolean mouseReleased(Click click) {
        dragging = null;
        return super.mouseReleased(click);
    }

    @Override
    public void removed() {
        ConfigManager.save();
        super.removed();
    }

    @Override
    public boolean shouldPause() { return false; }

    private static boolean inside(double mx, double my, int left, int top, int right, int bottom) {
        return mx >= left && mx <= right && my >= top && my <= bottom;
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    private static final class PanelState {
        int x;
        int y;
        boolean open = true;

        PanelState(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
}
