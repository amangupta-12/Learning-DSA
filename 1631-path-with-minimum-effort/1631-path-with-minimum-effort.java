class Pair{
    int diff;
    int i;
    int j;
        Pair(int diff, int i, int j){
            this.diff = diff;
            this.i = i;
            this.j = j;
        }
}
class Solution {
    public int minimumEffortPath(int[][] heights) {
        PriorityQueue<Pair> pq = new PriorityQueue<Pair>((a,b) -> Integer.compare(a.diff,b.diff));
        int n = heights.length;
        int m = heights[0].length;

        int[][] dist = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                dist[i][j] = Integer.MAX_VALUE;
            }
        }
        dist[0][0] = 0;
        pq.add(new Pair(0,0,0));
        int[] dirx = {0,0,-1,1};
        int[] diry = {-1,1,0,0};
        while(!pq.isEmpty()){
            Pair curr = pq.poll();
            int diff = curr.diff;
            int i = curr.i;
            int j = curr.j;
            
            if(diff > dist[i][j]) continue;
            if(i == n-1 && j == m-1) return diff;
            for(int k =0;k<4;k++){
                int x = i + dirx[k];
                int y = j + diry[k];

                if(x < 0 || y < 0 || x >= n || y >= m ){
                    continue;
                }
                int newEffort = Math.max(Math.abs(heights[i][j]-heights[x][y]),diff);

                if(dist[x][y] > newEffort){
                    dist[x][y] = newEffort;
                    pq.add(new Pair(newEffort,x,y));
                }

            }
        }
        return 0;
    }
}