package dev.codespire.test;

/** TEST-pr681b: a small class for a live check. Close without merge. */
public final class TestPage {
    private TestPage() {
    }

    /** Returns the number of pages that hold {@code items} rows, {@code size} rows on each page. */
    public static int pages(int items, int size) {
        return items / size;
    }
}
