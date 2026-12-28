class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                diff[Math.max(0, i - v)]++;
                diff[Math.min(n - 1, i + v) + 1]--;
            }
        }

        int res = 0, cover = 0, run = 0;
        for (int p = 0; p < n; p++) {
            cover += diff[p];
            if (cover > 0) {
                res += (run + 2) / 3;
                run = 0;
            } else {
                run++;
            }
        }
        res += (run + 2) / 3;
        return res;
    }
}