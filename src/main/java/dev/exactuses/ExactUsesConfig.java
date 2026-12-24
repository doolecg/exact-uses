package dev.exactuses;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** The settings in {@code config/exactuses.json}. A value that cannot be used is replaced by its default. */
public final class ExactUsesConfig {
    private static final int DEFAULT_PLAIN_COLOR = 0xFFFFFFFF;
    private static final float DEFAULT_SCALE = 0.375F;
    private static final float MIN_SCALE = 0.25F;
    private static final float MAX_SCALE = 1.0F;

    private static final long MAX_FILE_BYTES = 16 * 1024;

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

    private final boolean enabled;
    private final boolean percent;
    private final boolean hideBar;
    private final boolean showUndamaged;
    private final boolean colored;
    private final int plainColor;
    private final boolean shadow;
    private final float scale;

    private ExactUsesConfig(FileLayout file) {
        enabled = file.enabled;
        percent = file.percent;
        hideBar = file.hideBar;
        showUndamaged = file.showUndamaged;
        colored = file.colored;
        plainColor = parseColor(file.plainColor);
        shadow = file.shadow;
        scale = checkedScale(file.scale);
    }

    public boolean enabled() {
        return enabled;
    }

    public boolean percent() {
        return percent;
    }

    public boolean hideBar() {
        return hideBar;
    }

    public boolean showUndamaged() {
        return showUndamaged;
    }

    public boolean colored() {
        return colored;
    }

    public int plainColor() {
        return plainColor;
    }

    public boolean shadow() {
        return shadow;
    }

    public float scale() {
        return scale;
    }

    static ExactUsesConfig load(Path file) {
        FileLayout layout = null;
        if (Files.isRegularFile(file)) {
            layout = read(file);
        } else {
            writeDefaults(file);
        }
        return new ExactUsesConfig(layout != null ? layout : new FileLayout());
    }

    private static FileLayout read(Path file) {
        try {
            if (Files.size(file) > MAX_FILE_BYTES) {
                ExactUses.LOGGER.warn("{} is too large to be a settings file, using defaults", file.getFileName());
                return null;
            }
            try (Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
                return GSON.fromJson(reader, FileLayout.class);
            }
        } catch (IOException | RuntimeException e) {
            ExactUses.LOGGER.warn("Could not read {}, using defaults: {}", file.getFileName(), e.toString());
            return null;
        }
    }

    private static void writeDefaults(Path file) {
        try {
            Files.createDirectories(file.getParent());
            try (Writer writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
                GSON.toJson(new FileLayout(), writer);
            }
        } catch (IOException | RuntimeException e) {
            ExactUses.LOGGER.warn("Could not create {}: {}", file.getFileName(), e.toString());
        }
    }

    private static float checkedScale(float scale) {
        // Written this way round so that NaN is refused as well.
        if (scale >= MIN_SCALE && scale <= MAX_SCALE) {
            return scale;
        }
        ExactUses.LOGGER.warn(
                "Ignoring \"scale\" in the config, it has to be between {} and {}", MIN_SCALE, MAX_SCALE);
        return DEFAULT_SCALE;
    }

    private static int parseColor(String text) {
        if (text != null) {
            String hex = text.startsWith("#") ? text.substring(1) : text;
            if (hex.length() == 6) {
                try {
                    return 0xFF000000 | Integer.parseInt(hex, 16);
                } catch (NumberFormatException e) {
                    // Not hex digits: handled below, the same as the wrong length.
                }
            }
        }
        ExactUses.LOGGER.warn("Ignoring \"plainColor\" in the config, it has to be six hex digits like \"FFFFFF\"");
        return DEFAULT_PLAIN_COLOR;
    }

    /** The file as Gson reads and writes it. An option missing from the file keeps the value given here. */
    private static final class FileLayout {
        boolean enabled = true;
        boolean percent = false;
        boolean hideBar = false;
        boolean showUndamaged = false;
        boolean colored = true;
        String plainColor = "FFFFFF";
        boolean shadow = true;
        float scale = DEFAULT_SCALE;
    }
}
