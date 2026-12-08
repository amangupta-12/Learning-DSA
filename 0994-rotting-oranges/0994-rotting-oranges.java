class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        Queue<int[]> q = new LinkedList<>();

        int fresh = 0;
        for(int i = 0;i<n;i++){
            for(int j = 0;j < m;j++){
                if(grid[i][j] == 2){
                    q.add(new int[]{i,j});
                }else if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }
        int[] dirx = {0,0,-1,1};
        int[] diry = {-1,1,0,0};

        int time = 0;
        while(!q.isEmpty() && fresh > 0){
            int size = q.size();

            while(size-- > 0){
                int[] curr = q.poll(); 
                int i = curr[0];
                int j = curr[1];
                for(int k = 0;k<4;k++){
                    int vi = i + dirx[k];
                    int vj = j + diry[k];

                    if(vi < 0 || vj < 0 || vi >= n || vj >= m) continue;

                    if(grid[vi][vj] == 0 || grid[vi][vj] == 2) continue;

                    grid[vi][vj] = 2;
                    fresh--;

                    q.add(new int[]{vi,vj});
                }
            }
            time++;
        }

        
        return (fresh == 0) ? time : -1;
    }
}