package moduifixes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import net.minecraft.locale.Language;

public final class Lang {
    private static final String MCJTY = "moduifixes.mcjty.";
    private static final String MCJTY_PARAM = MCJTY + "param.";

    private Lang() {
    }

    public static String get(String key) {
        try {
            Language lang = Language.getInstance();
            return lang.has(key) ? lang.getOrDefault(key) : null;
        } catch (Throwable t) {
            return null;
        }
    }

    public static String getOr(String key, String fallback) {
        String value = get(key);
        return value != null ? value : fallback;
    }

    public static String mcjty(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        return getOr(MCJTY + text, text);
    }

    public static List<String> mcjtyLines(List<String> lines) {
        if (lines == null || lines.isEmpty()) {
            return lines;
        }
        String joined = get(MCJTY + String.join("\n", lines));
        if (joined != null) {
            return new ArrayList<>(Arrays.asList(joined.split("\n", -1)));
        }
        List<String> out = new ArrayList<>(lines.size());
        boolean changed = false;
        for (String line : lines) {
            String translated = mcjty(line);
            changed |= translated != line;
            out.add(translated);
        }
        return changed ? out : lines;
    }

    public static String mcjtyParam(String text) {
        if (text != null && text.length() >= 2 && text.charAt(0) == '§') {
            return text.substring(0, 2) + mcjtyParamPlain(text.substring(2));
        }
        return mcjtyParamPlain(text);
    }

    private static String mcjtyParamPlain(String value) {
        if (value == null || value.isEmpty()) {
            return value;
        }
        String whole = get(MCJTY_PARAM + value);
        if (whole != null) {
            return whole;
        }
        String[] parts = value.split(", ", -1);
        if (parts.length < 2) {
            return value;
        }
        boolean changed = false;
        for (int i = 0; i < parts.length; i++) {
            String translated = get(MCJTY_PARAM + parts[i]);
            if (translated != null) {
                parts[i] = translated;
                changed = true;
            }
        }
        return changed ? String.join(", ", parts) : value;
    }
}
