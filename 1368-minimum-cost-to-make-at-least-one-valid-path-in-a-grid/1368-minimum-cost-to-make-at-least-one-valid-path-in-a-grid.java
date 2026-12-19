class Pair{
    int cost;
    int i;
    int j;
    Pair(int cost , int i , int j){
        this.cost = cost;
        this.i = i;
        this.j = j;
    }
}
class Solution {
    public int minCost(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int[][] cost = new int[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                cost[i][j] = Integer.MAX_VALUE;
            }
        }
        int[] dirx = {0,0,-1,1};
        int[] diry  = {-1,1,0,0};
        PriorityQueue<Pair> q = new PriorityQueue<>((a,b)->Integer.compare(a.cost , b.cost));
            q.add(new Pair(0,0,0));
            cost[0][0] = 0;

            int[] expected = {2,1,4,3};
            while(!q.isEmpty()){
                Pair curr = q.poll();
                int costy = curr.cost;
                int i = curr.i;
                int j = curr.j;

                if(cost[i][j] < costy) continue;  
                for(int k =0;k<4;k++){
                    int x = i + dirx[k];
                    int y = j + diry[k];
                    int currCost = 0;

                    if(x < 0 || y < 0 || x >= n || y >= m) continue;

                    currCost = (grid[i][j] == expected[k]) ? 0 : 1;
                    currCost += costy;

                    if(cost[x][y] > currCost){
                        cost[x][y] = currCost;
                        q.add(new Pair(currCost,x,y));
                    }

                }

            }
        return cost[n-1][m-1];
    }
}