package me.counds.counds_anchor_optimizer.Util;

import java.util.Locale;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

public final class FeaturedServerStyle {
    public static final String XENOR_ADDRESS = "xenor.us";
    public static final String XENOR_STATIC_NAME = "§5§lXenor";
    private static final long LOOP_MILLIS = 4800L;
    private static final String[] GLYPHS = {"§lX", "§le", "§ln", "§lo", "§lr"};
    private static final int[] PURPLE_STOPS = {0xFF7B2CBF, 0xFF9D4EDD, 0xFFC77DFF, 0xFFE0AAFF, 0xFFC77DFF, 0xFF9D4EDD};

    public static boolean isXenor(String address) {
        String host = normalizeHost(address);
        return host.equals(XENOR_ADDRESS) || host.endsWith("." + XENOR_ADDRESS);
    }

    public static int drawXenorName(DrawContext context, TextRenderer renderer, int x, int y) {
        float phase = (float) (System.currentTimeMillis() % LOOP_MILLIS) / LOOP_MILLIS;
        int drawX = x;

        for (int i = 0; i < GLYPHS.length; i++) {
            float position = (float) i / GLYPHS.length - phase;
            if (position < 0.0F) {
                position += 1.0F;
            }

            context.drawTextWithShadow(renderer, GLYPHS[i], drawX, y, interpolate(position, PURPLE_STOPS));
            drawX += renderer.getWidth(GLYPHS[i]);
        }

        return drawX;
    }

    private static int interpolate(float position, int[] colors) {
        float scaled = position * colors.length;
        int index = (int) scaled;
        float amount = smoothStep(scaled - index);
        int left = colors[index % colors.length];
        int right = colors[(index + 1) % colors.length];
        int red = lerp(left >> 16 & 0xFF, right >> 16 & 0xFF, amount);
        int green = lerp(left >> 8 & 0xFF, right >> 8 & 0xFF, amount);
        int blue = lerp(left & 0xFF, right & 0xFF, amount);
        return 0xFF000000 | red << 16 | green << 8 | blue;
    }

    private static float smoothStep(float value) {
        return value * value * (3.0F - 2.0F * value);
    }

    private static int lerp(int left, int right, float amount) {
        return Math.round(left + (right - left) * amount);
    }

    private static String normalizeHost(String address) {
        if (address == null) {
            return "";
        }

        String host = address.trim().toLowerCase(Locale.ROOT);
        int colon = host.indexOf(':');
        if (colon >= 0 && colon == host.lastIndexOf(':')) {
            host = host.substring(0, colon);
        }

        return host.endsWith(".") ? host.substring(0, host.length() - 1) : host;
    }

    private FeaturedServerStyle() {
    }
}