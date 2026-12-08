class Solution {
    Queue<int[]> q = new LinkedList<>();

    void dfs(int i, int j, int[][] grid) {
        if (i < 0 || j < 0 || i >= grid.length || j >= grid.length)
            return;
        if (grid[i][j] == 1) {
            grid[i][j] = -1;
            q.add(new int[] { i, j });
        } else {
            return;
        }

        dfs(i + 1, j, grid);
        dfs(i - 1, j, grid);
        dfs(i, j - 1, grid);
        dfs(i, j + 1, grid);
    }

    public int shortestBridge(int[][] grid) {
        int n = grid.length;
        boolean visit = false;
        for (int i = 0; i < n; i++) {
            if (visit)
                break;
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    dfs(i, j, grid);
                    visit = true;
                    break;
                }
            }
        }

        int steps = 0;
        int[] dirx = { 0, 0, -1, 1 };
        int[] diry = { -1, 1, 0, 0 };

        while (!q.isEmpty()) {
            int size = q.size();
            while (size-- > 0) {
                int[] curr = q.poll();
                int i = curr[0];
                int j = curr[1];

                for (int k = 0; k < 4; k++) {
                    int vi = i + dirx[k];
                    int vj = j + diry[k];

                    if (vi < 0 || vj < 0 || vi >= n || vj >= n)
                        continue;

                    if (grid[vi][vj] == -1)
                        continue;

                    if (grid[vi][vj] == 1) {
                        return steps;
                    }

                    grid[vi][vj] = -1;

                    q.add(new int[] { vi, vj });
                }
            }
            steps++;
        }
        return 0;
    }
}