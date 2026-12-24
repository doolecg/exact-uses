package dev.exactuses;

import java.nio.file.Path;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ExactUses {
    public static final String MOD_ID = "exactuses";
    public static final Logger LOGGER = LoggerFactory.getLogger("Exact Uses");

    private final Path configFile =
            Minecraft.getInstance().gameDirectory.toPath().resolve("config").resolve("exactuses.json");
    private volatile DurabilityLabels labels;
    private ItemStack barHiddenFor;

    private ExactUses() {
        reloadConfig();
    }

    public static ExactUses get() {
        return Holder.INSTANCE;
    }

    public DurabilityLabels labels() {
        return labels;
    }

    public void hideBarFor(ItemStack stack) {
        barHiddenFor = stack;
    }

    public boolean hidesBarOf(ItemStack stack) {
        return barHiddenFor == stack;
    }

    public void reloadConfig() {
        labels = new DurabilityLabels(ExactUsesConfig.load(configFile));
    }

    private static final class Holder {
        private static final ExactUses INSTANCE = new ExactUses();
    }
}
