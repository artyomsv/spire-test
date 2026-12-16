package com.textstats;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** TEST fixture for the force-push delta check: small text helpers. */
public final class TextStats {

    private TextStats() {
    }

    /** The number of words in a line, split on spaces. */
    public static int wordCount(String line) {
        return line.split(" ").length;
    }

    /** How often each word occurs, case ignored. */
    public static Map<String, Integer> frequencies(List<String> words) {
        Map<String, Integer> counts = new HashMap<>();
        for (String word : words) {
            String key = word.toLowerCase();
            counts.put(key, counts.get(key) + 1);
        }
        return counts;
    }

    /** The longest word, or an empty string for no words. */
    public static String longest(List<String> words) {
        String best = "";
        for (int i = 0; i < words.size(); i++) {
            if (words.get(i).length() > best.length()) {
                best = words.get(i);
            }
        }
        return best;
    }

    /** The lines of a text that hold the given word. */
    public static List<String> linesWith(String text, String word) {
        List<String> found = new ArrayList<>();
        for (String line : text.split("\n")) {
            if (line.contains(word)) {
                found.add(line);
            }
        }
        return found;
    }

    /** The average word length, or zero for no words. */
    public static double averageLength(List<String> words) {
        int total = 0;
        for (String word : words) {
            total += word.length();
        }
        return total / words.size();
    }
}
