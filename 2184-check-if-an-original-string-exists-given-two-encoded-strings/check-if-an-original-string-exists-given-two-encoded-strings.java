class Solution {
    private String s1, s2;
    private int n, m;
    private Boolean[][][] memo;
    private static final int OFFSET = 1000;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        n = s1.length();
        m = s2.length();
        memo = new Boolean[n + 1][m + 1][2001];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) return diff == 0;
        if (memo[i][j][diff + OFFSET] != null) return memo[i][j][diff + OFFSET];

        boolean res = false;

        if (i < n && Character.isDigit(s1.charAt(i))) {
            // consume 1..3 digits from s1 as a number
            int num = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num)) { res = true; break; }
            }
        } else if (j < m && Character.isDigit(s2.charAt(j))) {
            // consume 1..3 digits from s2 as a number
            int num = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - num)) { res = true; break; }
            }
        } else if (diff > 0) {
            // s1 is ahead, so s2 must supply a letter
            if (j < m) res = dfs(i, j + 1, diff - 1);
        } else if (diff < 0) {
            // s2 is ahead, so s1 must supply a letter
            if (i < n) res = dfs(i + 1, j, diff + 1);
        } else {
            // diff == 0: both next chars are letters and must match
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                res = dfs(i + 1, j + 1, 0);
            }
        }

        return memo[i][j][diff + OFFSET] = res;
    }
}