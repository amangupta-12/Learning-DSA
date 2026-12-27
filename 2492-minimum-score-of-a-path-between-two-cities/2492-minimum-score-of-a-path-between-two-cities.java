class Solution {
    public int minScore(int n, int[][] roads) {

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for(int i = 0;i<=n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0;i<roads.length;i++){
            int u = roads[i][0];
            int v = roads[i][1];
            int wt = roads[i][2];

            adj.get(u).add(new int[]{v,wt});
            adj.get(v).add(new int[]{u,wt});
        }
        int[] vis = new int[n+1];

     Queue<Integer> q = new LinkedList<>();

        vis[1] = 1;
        q.add(1);
        int min = Integer.MAX_VALUE;
        while(!q.isEmpty()){
            int node = q.poll();

            for(int[] curr : adj.get(node)){
                int u =  curr[0];
                int wt =  curr[1];

            min = Math.min(wt , min);

                if(vis[u] == 0){
                    vis[u] = 1;
                    q.add(u);
                }
            }
        }
        return min;
    }
}