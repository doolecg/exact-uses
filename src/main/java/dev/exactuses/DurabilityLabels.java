package dev.exactuses;

import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;

/** Decides which items get a number, and what it says, how it looks and where it goes. */
public final class DurabilityLabels {
    private static final int SLOT_SIZE = 16;
    /** Height of a digit. The font's line height of 9 leaves a row for letters that hang down. */
    private static final int TEXT_HEIGHT = 8;
    /** Where the vanilla bar starts inside the slot. */
    private static final int BAR_TOP = 13;
    private static final int BAR_LEFT = 2;

    private static final int THOUSANDS_FROM = 10_000;

    /** Labels are asked for on every frame, so the common ones are kept instead of being built each time. */
    private final String[] countCache = new String[2048];
    private final String[] percentCache = new String[101];
    private final ExactUsesConfig config;

    DurabilityLabels(ExactUsesConfig config) {
        this.config = config;
    }

    public boolean wants(ItemStack stack) {
        return config.enabled() && stack.isDamageableItem() && (stack.isDamaged() || config.showUndamaged());
    }

    public boolean hidesBar() {
        return config.hideBar();
    }

    public String text(ItemStack stack) {
        int max = stack.getMaxDamage();
        int left = Math.max(0, max - stack.getDamageValue());
        if (config.percent()) {
            int share = max <= 0 ? 0 : (int) Math.min(100L, left * 100L / max);
            // An item that still works never reads 0%.
            return percent(left > 0 ? Math.max(1, share) : 0);
        }
        if (left >= THOUSANDS_FROM) {
            return left / 1000 + "k";
        }
        if (left >= countCache.length) {
            return Integer.toString(left);
        }

        String cached = countCache[left];
        if (cached == null) {
            cached = Integer.toString(left);
            countCache[left] = cached;
        }
        return cached;
    }

    public int color(ItemStack stack) {
        return config.colored() ? 0xFF000000 | stack.getBarColor() : config.plainColor();
    }

    public boolean shadow() {
        return config.shadow();
    }

    /** The configured size, raised if needed so that a font pixel is never thinner than a screen pixel. */
    public float scale() {
        float guiScale = Minecraft.getInstance().getWindow().getGuiScale();
        return guiScale > 0.0F ? Math.max(config.scale(), 1.0F / guiScale) : config.scale();
    }

    public float textX(int slotX, int textWidth) {
        if (config.hideBar()) {
            return slotX + (SLOT_SIZE - textWidth * scale()) / 2.0F;
        }
        return slotX + BAR_LEFT;
    }

    public float textY(int slotY) {
        int restsOn = config.hideBar() ? SLOT_SIZE : BAR_TOP;
        return slotY + restsOn - TEXT_HEIGHT * scale();
    }

    private String percent(int value) {
        String cached = percentCache[value];
        if (cached == null) {
            cached = value + "%";
            percentCache[value] = cached;
        }
        return cached;
    }
}
