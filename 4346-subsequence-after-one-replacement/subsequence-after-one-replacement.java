class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length(), n = t.length();

        // pre[i]: number of chars of t used to match s[0..i-1] (n+1 = impossible)
        int[] pre = new int[m + 1];
        pre[0] = 0;
        for (int i = 0; i < m; i++) {
            if (pre[i] > n) { pre[i + 1] = n + 1; continue; }
            int j = pre[i];
            while (j < n && t.charAt(j) != s.charAt(i)) j++;
            pre[i + 1] = (j < n) ? j + 1 : n + 1;
        }

        // suf[i]: start index in t of match for s[i..m-1] (-1 = impossible)
        int[] suf = new int[m + 1];
        suf[m] = n;
        for (int i = m - 1; i >= 0; i--) {
            if (suf[i + 1] < 0) { suf[i] = -1; continue; }
            int j = suf[i + 1] - 1;
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            suf[i] = j; // -1 if not found
        }

        // pick a free position in t for the replaced character
        for (int i = 0; i < m; i++) {
            if (suf[i + 1] >= 0 && pre[i] < suf[i + 1]) return true;
        }
        return false;
    }
}