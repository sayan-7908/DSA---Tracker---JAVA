class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        return count(grid, m, n, false) + count(grid, m, n, true);
    }

    private int count(int[][] g, int m, int n, boolean inverse) {
        int[] prev = new int[n + 2], cur = new int[n + 2];
        int res = 0;
        for (int step = 0; step < m; step++) {
            int i = inverse ? step : m - 1 - step;
            for (int j = 0; j < n; j++) {
                if (g[i][j] == 0) {
                    cur[j + 1] = 0;
                } else {
                    cur[j + 1] = 1 + Math.min(prev[j], Math.min(prev[j + 1], prev[j + 2]));
                    res += cur[j + 1] - 1;
                }
            }
            int[] t = prev; prev = cur; cur = t;
        }
        return res;
    }
}