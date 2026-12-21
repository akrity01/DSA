
import java.util.*;

class Solution {

    public boolean possiblyEquals(String s1, String s2) {

        HashSet<String> visited = new HashSet<>();

        return dfs(s1, s2, 0, 0, 0, visited);
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff,
                        HashSet<String> visited) {

        // Both strings completely processed
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        // Avoid repeating the same state
        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        visited.add(key);

        // Case 1: Process digits in s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < s1.length()
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(s1, s2, k + 1, j,
                        diff + num, visited)) {
                    return true;
                }
            }
        }

        // Case 2: Process digits in s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length()
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(s1, s2, i, k + 1,
                        diff - num, visited)) {
                    return true;
                }
            }
        }

        // Case 3: s1 has extra unmatched characters
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (dfs(s1, s2, i, j + 1,
                    diff - 1, visited)) {
                return true;
            }
        }

        // Case 4: s2 has extra unmatched characters
        else if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(s1, s2, i + 1, j,
                    diff + 1, visited)) {
                return true;
            }
        }

        // Case 5: Both sides aligned, compare letters
        else if (diff == 0 && i < s1.length()
                && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))) {

            if (s1.charAt(i) == s2.charAt(j)) {

                if (dfs(s1, s2, i + 1, j + 1,
                        0, visited)) {
                    return true;
                }
            }
        }

        return false;
    }
}
