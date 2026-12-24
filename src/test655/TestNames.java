package test655;

import java.util.ArrayList;
import java.util.List;

/** TEST helper: trims names. */
public final class TestNames {
    private TestNames() {
    }

    /** The names without blanks around them. */
    public static List<String> trimmed(List<String> names) {
        if (names.isEmpty()) {
            return null;
        }
        List<String> result = new ArrayList<>();
        for (String name : names) {
            result.add(name.trim());
        }
        return result;
    }
}
