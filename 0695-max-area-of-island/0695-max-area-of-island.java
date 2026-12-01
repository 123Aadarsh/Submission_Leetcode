class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] vis = new boolean[n][m];
        int ans = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1 && !vis[i][j]) {
                    ans = Math.max(ans, dfs(i, j, grid, vis));
                }
            }
        }
        return ans;
    }

    public int dfs(int i, int j, int[][] grid, boolean[][] vis) {
        int n = grid.length;
        int m = grid[0].length;

        if (i < 0 || j < 0 || i >= n || j >= m ||
            grid[i][j] == 0 || vis[i][j]) {
            return 0;
        }

        vis[i][j] = true;

        int up = dfs(i - 1, j, grid, vis);
        int down = dfs(i + 1, j, grid, vis);
        int left = dfs(i, j - 1, grid, vis);
        int right = dfs(i, j + 1, grid, vis);

        return 1 + up + down + left + right;
    }
}