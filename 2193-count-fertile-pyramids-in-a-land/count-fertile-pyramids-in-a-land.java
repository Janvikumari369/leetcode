
class Solution {
    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;
        int ans = 0;

        // Normal pyramids
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    continue;
                }

                int height = 1;

                while (i + height < m &&
                       j - height >= 0 &&
                       j + height < n) {

                    boolean valid = true;

                    for (int k = j - height; k <= j + height; k++) {
                        if (grid[i + height][k] == 0) {
                            valid = false;
                            break;
                        }
                    }

                    if (!valid) {
                        break;
                    }

                    ans++;
                    height++;
                }
            }
        }

        // Inverted pyramids
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    continue;
                }

                int height = 1;

                while (i - height >= 0 &&
                       j - height >= 0 &&
                       j + height < n) {

                    boolean valid = true;

                    for (int k = j - height; k <= j + height; k++) {
                        if (grid[i - height][k] == 0) {
                            valid = false;
                            break;
                        }
                    }

                    if (!valid) {
                        break;
                    }

                    ans++;
                    height++;
                }
            }
        }

        return ans;
    }
}
