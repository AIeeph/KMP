import java.util.*;

public class KMP {
    public static void main(String[] args) {
        String shortText = "ababcabcababd";
        String shortPattern = "abab";

        String mediumText = "aaaaaa";
        String mediumPattern = "aa";

        // Long string: "Algorithms" repeated 30 times
        StringBuilder longTextBuilder = new StringBuilder();
        String longPattern = "Algorithms";
        for (int i = 0; i < 30; i++) {
            longTextBuilder.append(longPattern);
        }
        String longText = longTextBuilder.toString();

        runTest(shortText, shortPattern);
        runTest(mediumText, mediumPattern);
        runTest(longText, longPattern);
    }

    static void runTest(String text, String pattern) {
        System.out.println("------------------------------------------------");
        System.out.println("Text length: " + text.length());
        System.out.println("Pattern: " + pattern);

        int[] positions = kmpSearch(text, pattern);

        if (positions.length == 0) {
            System.out.println("Matches at: none");
        } else {
            System.out.print("Matches at: ");
            for (int p : positions) System.out.print(p + " ");
            System.out.println("\nTotal matches: " + positions.length);
        }
        System.out.println("------------------------------------------------\n");
    }

    static int[] kmpSearch(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();
        if (m == 0 || n == 0 || m > n) return new int[0];

        int[] lps = buildLPS(pattern);
        ArrayList<Integer> matches = new ArrayList<>();
        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j > 0 && text.charAt(i) != pattern.charAt(j))
                j = lps[j - 1];
            if (text.charAt(i) == pattern.charAt(j)) j++;
            if (j == m) {
                matches.add(i - m + 1);
                j = lps[j - 1];
            }
        }

        int[] result = new int[matches.size()];
        for (int k = 0; k < matches.size(); k++) result[k] = matches.get(k);
        return result;
    }

    static int[] buildLPS(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;
        lps[0] = 0;

        int i = 1;
        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps;
    }
}
