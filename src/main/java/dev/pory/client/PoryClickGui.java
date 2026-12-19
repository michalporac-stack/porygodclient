
package dev.pory.client;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

public final class PoryClickGui extends Screen {
    private static final int BACKGROUND = 0xE916161E;
    private static final int PANEL = 0xFF22222D;
    private static final int ACCENT = 0xFF8B6CFF;
    private static final int TEXT = 0xFFF2F2F7;
    private static final int MUTED = 0xFFB7B5C5;

    private final List<String> modules =
        new ArrayList<>(PoryClient.MODULES.all().keySet());

    public PoryClickGui() {
        super(Text.literal("Pory Client"));
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx, mouseX, mouseY, delta);

        int panelW = 300;
        int panelH = 92 + modules.size() * 29;
        int left = (width - panelW) / 2;
        int top = (height - panelH) / 2;

        ctx.fill(left, top, left + panelW, top + panelH, BACKGROUND);
        ctx.fill(left, top, left + panelW, top + 3, ACCENT);

        ctx.drawText(textRenderer, "PORY CLIENT",
            left + 16, top + 14, TEXT, true);
        ctx.drawText(textRenderer, "MODULES / RIGHT SHIFT TO OPEN",
            left + 16, top + 31, MUTED, false);

        for (int i = 0; i < modules.size(); i++) {
            String name = modules.get(i);
            int rowY = top + 55 + i * 29;

            boolean enabled = PoryClient.MODULES.isEnabled(name);
            boolean hovered = mouseX >= left + 12
                && mouseX <= left + panelW - 12
                && mouseY >= rowY && mouseY <= rowY + 24;

            ctx.fill(left + 12, rowY, left + panelW - 12,
                rowY + 24, hovered ? 0xFF343444 : PANEL);

            ctx.drawText(textRenderer, name,
                left + 22, rowY + 8, TEXT, false);

            ctx.drawText(textRenderer, enabled ? "ON" : "OFF",
                left + panelW - 44, rowY + 8,
                enabled ? ACCENT : MUTED, false);
        }

        ctx.drawText(textRenderer,
            "Click a module to toggle it  -  ESC to close",
            left + 16, top + panelH - 20, MUTED, false);

        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() == 0) {
            double mouseX = click.x();
            double mouseY = click.y();

            int panelW = 300;
            int panelH = 92 + modules.size() * 29;
            int left = (width - panelW) / 2;
            int top = (height - panelH) / 2;

            for (int i = 0; i < modules.size(); i++) {
                int rowY = top + 55 + i * 29;

                if (mouseX >= left + 12
                    && mouseX <= left + panelW - 12
                    && mouseY >= rowY
                    && mouseY <= rowY + 24) {
                    PoryClient.MODULES.toggle(modules.get(i));
                    return true;
                }
            }
        }

        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}

