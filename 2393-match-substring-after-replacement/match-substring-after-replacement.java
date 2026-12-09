
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        int n = s.length();
        int m = sub.length();

        if (m > n) {
            return false;
        }

        // Support ASCII characters
        boolean[][] canReplace = new boolean[128][128];

        for (int i = 0; i < mappings.length; i++) {
            char oldChar = mappings[i][0];
            char newChar = mappings[i][1];

            canReplace[oldChar][newChar] = true;
        }

        for (int start = 0; start <= n - m; start++) {

            boolean matched = true;

            for (int j = 0; j < m; j++) {

                char subChar = sub.charAt(j);
                char sChar = s.charAt(start + j);

                if (subChar != sChar &&
                    !canReplace[subChar][sChar]) {

                    matched = false;
                    break;
                }
            }

            if (matched) {
                return true;
            }
        }

        return false;
    }
}
