class Solution {

    void dfs(int i, int j, int[][] grid, int[][] vis) {
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length)
            return;

        if (vis[i][j] == 0 && grid[i][j] == 1) {
            vis[i][j] = 1;
            dfs(i + 1, j, grid, vis);
            dfs(i - 1, j, grid, vis);
            dfs(i, j + 1, grid, vis);
            dfs(i, j - 1, grid, vis);
        }
    }

    public int numEnclaves(int[][] grid) {

        int[][] vis = new int[grid.length][grid[0].length];

        for (int i = 0; i < grid.length; i++) {
            dfs(i, 0, grid, vis);
            dfs(i, grid[0].length - 1, grid, vis);
        }

        for (int j = 0; j < grid[0].length; j++) {
            dfs(0, j, grid, vis);
            dfs(grid.length - 1, j, grid, vis);
        }

        int land = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (vis[i][j] == 0 && grid[i][j] == 1) {
                    land++;
                }
            }
        }

        return land;
    }
}