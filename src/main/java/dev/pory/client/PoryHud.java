package dev.pory.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

public final class PoryHud {
    private static final int PANEL = 0xA91A1A22;
    private static final int ACCENT = 0xFF8B6CFF;
    private static final int WHITE = 0xFFF2F2F7;
    private static final int MUTED = 0xFFB7B5C5;

    public static void render(DrawContext ctx, net.minecraft.client.render.RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.options.hudHidden) return;
        if (!PoryClient.MODULES.isEnabled("Custom HUD")) return;

        int x = 8;
        int y = 8;
        ctx.fill(x, y, x + 116, y + 22, PANEL);
        ctx.fill(x, y, x + 3, y + 22, ACCENT);
        ctx.drawText(mc.textRenderer, Text.literal("PORY CLIENT"), x + 10, y + 7, WHITE, true);

        int lineY = y + 29;
        if (PoryClient.MODULES.isEnabled("Coordinates")) {
            String coords = String.format("XYZ  %.1f  %.1f  %.1f",
                mc.player.getX(), mc.player.getY(), mc.player.getZ());
            lineY = panelLine(ctx, mc, x, lineY, coords);
        }

        if (PoryClient.MODULES.isEnabled("FPS & Ping")) {
            int ping = -1;
            if (mc.getNetworkHandler() != null) {
                var entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
                if (entry != null) ping = entry.getLatency();
            }
            String pingText = ping < 0 ? "Ping  --" : "Ping  " + ping + " ms";
            lineY = panelLine(ctx, mc, x, lineY, "FPS  " + mc.getCurrentFps() + "  |  " + pingText);
        }

        if (PoryClient.MODULES.isEnabled("Keystrokes")) {
            boolean w = mc.options.forwardKey.isPressed();
            boolean a = mc.options.leftKey.isPressed();
            boolean s = mc.options.backKey.isPressed();
            boolean d = mc.options.rightKey.isPressed();
            String keys = (w ? "[W]" : " W ") + " " +
                (a ? "[A]" : " A ") + " " +
                (s ? "[S]" : " S ") + " " +
                (d ? "[D]" : " D ");
            lineY = panelLine(ctx, mc, x, lineY, "Keys  " + keys);
        }

        if (PoryClient.MODULES.isEnabled("Armor HUD")) {
            lineY = panelLine(ctx, mc, x, lineY, "Armor");
            EquipmentSlot[] slots = {
                EquipmentSlot.HEAD, EquipmentSlot.CHEST,
                EquipmentSlot.LEGS, EquipmentSlot.FEET
            };
            String[] labels = {"H", "C", "L", "B"};
            for (int i = 0; i < slots.length; i++) {
                ItemStack stack = mc.player.getEquippedStack(slots[i]);
                String value = stack.isEmpty() ? "--" :
                    (stack.isDamageable() ?
                        Math.max(0, stack.getMaxDamage() - stack.getDamage()) + " left" :
                        stack.getName().getString());
                lineY = panelLine(ctx, mc, x, lineY, labels[i] + "  " + value);
            }
        }
    }

    private static int panelLine(DrawContext ctx, MinecraftClient mc, int x, int y, String text) {
        int width = Math.max(116, mc.textRenderer.getWidth(text) + 18);
        ctx.fill(x, y, x + width, y + 16, PANEL);
        ctx.drawText(mc.textRenderer, Text.literal(text), x + 8, y + 4, MUTED, true);
        return y + 19;
    }

    private PoryHud() {}
}
