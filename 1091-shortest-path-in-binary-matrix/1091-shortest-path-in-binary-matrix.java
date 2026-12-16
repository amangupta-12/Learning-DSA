class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int[][] vis = new int[grid.length][grid.length];
        int[][] cost  = new int[grid.length][grid.length];

        if(grid[0][0] == 1) return -1;
        if(grid.length == 1 && grid[0][0] == 0) return 1;

        q.add(new int[]{0,0});
        vis[0][0] = 1;
        cost[0][0] = 1;
        int[] dirx = {0,0,-1,1,1,-1,-1,1};
        int[] diry = {-1,1,0,0,1,-1,1,-1};
        

        while(!q.isEmpty()){
            int[] curr = q.poll();
            int i = curr[0];
            int j = curr[1];

         for(int k = 0;k<8;k++){
            int x = i + dirx[k];
            int y = j + diry[k];

            if(x < 0 || y < 0 || x >= grid.length || y >= grid[0].length){
                continue;
            }

            if(grid[x][y] == 1 || vis[x][y] == 1) continue;
            
            cost[x][y] = cost[i][j] + 1;

             q.add(new int[]{x,y});
            vis[x][y] = 1;

            if(x == grid.length-1 && y == grid.length-1) return cost[x][y];

            }
        }
        return -1;
    }
}