class Solution {
    public String minWindow(String s, String t) {
        int m = s.length();
        int[] need = new int[128];
        for (char c : t.toCharArray()) need[c]++;

        int missing = t.length();
        int left = 0, bestLen = Integer.MAX_VALUE, bestStart = 0;

        for (int right = 0; right < m; right++) {
            char c = s.charAt(right);
            if (need[c] > 0) missing--;
            need[c]--;

            while (missing == 0) {
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestStart = left;
                }
                char l = s.charAt(left++);
                need[l]++;
                if (need[l] > 0) missing++;
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
    }
}