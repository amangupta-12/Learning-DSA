class Pair{
    int cost;
    int i ;
    int j;
    Pair(int cost , int i , int j){
        this.cost = cost;
        this.i = i;
        this.j = j;
    }
}
class Solution {
    public int swimInWater(int[][] grid) {
      PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.cost, b.cost));

        int n = grid.length;
       
        int[][] dist = new int[n][n];
        for(int i = 0;i<n;i++){
            for(int j=0;j<n;j++){
                dist[i][j] = Integer.MAX_VALUE;
            }
        }

        pq.add(new Pair(grid[0][0],0,0));
        dist[0][0] = grid[0][0];

        int[] dirx = {0,0,-1,1};
        int[] diry = {-1,1,0,0};
        while (!pq.isEmpty()) {
            Pair curr = pq.poll();
            int cost = curr.cost;
            int j = curr.j;
            int i = curr.i;

            if (dist[i][j] < cost)
                continue;

                for(int k=0;k<4;k++){
                    int x = i + dirx[k];
                    int y = j + diry[k];

                if( x < 0 || y < 0 || x >= n || y >= n) continue;

                int newCost = Math.max(grid[x][y],cost);

                if (dist[x][y] > newCost ) {
                    dist[x][y] = newCost;
                    pq.add(new Pair(dist[x][y],x,y));
                }
            }
        }


        return (dist[n-1][n-1] == Integer.MAX_VALUE) ? -1 : dist[n-1][n-1];
    }
}