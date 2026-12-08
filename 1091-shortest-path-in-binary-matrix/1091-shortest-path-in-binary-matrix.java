class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        boolean[][] vis = new boolean[n][n];
        Queue<int[]> q = new LinkedList<>();

        int[][] dist = new int[n][n];

        if(grid[0][0] == 1) return -1;

        q.add(new int[]{0,0});
        vis[0][0] = true;
        
        int[] dirx = {-1,1,0,0,-1,-1,1,1};
        int[] diry = {0,0,-1,1,-1,1,1,-1};
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int i = curr[0];
            int j = curr[1];

            if(i == n-1 && j == n-1){
                return dist[i][j] + 1;
            }
            for(int k=0;k<8;k++){
                int vi = i + dirx[k];
                int vj = j + diry[k];

                if(vi < 0 || vj < 0 || vi >=n || vj>=n){
                    continue;
                }

                if(vis[vi][vj] || (grid[vi][vj] == 1)){
                    continue;
                }

                vis[vi][vj] = true;

                dist[vi][vj] = dist[i][j] + 1;

                q.add(new int[]{vi,vj});
            }
        }
        return -1;
    }
}