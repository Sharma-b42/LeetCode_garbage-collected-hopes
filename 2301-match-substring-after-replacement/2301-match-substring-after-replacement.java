class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];
        for (int c = 0; c < 128; c++) {
            canReplace[c][c] = true;
        }
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }

        char[] sChars = s.toCharArray();
        char[] subChars = sub.toCharArray();
        int n = sChars.length;
        int m = subChars.length;

        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            while (j < m && canReplace[subChars[j]][sChars[i + j]]) {
                j++;
            }
            if (j == m) {
                return true;
            }
        }

        return false;
    }
}