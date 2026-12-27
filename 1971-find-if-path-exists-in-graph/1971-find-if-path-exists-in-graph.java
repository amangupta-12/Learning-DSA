class Solution {
    public boolean validPath(int n, int[][] edges, int src, int dest) {
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for(int i = 0;i<=n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0;i<edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];

            adj.get(u).add(new int[]{v});
            adj.get(v).add(new int[]{u});
        }
        int[] vis = new int[n];

     Queue<Integer> q = new LinkedList<>();

        vis[src] = 1;
        q.add(src);

        while(!q.isEmpty()){
            int node = q.poll();

            for(int[] curr : adj.get(node)){
                int u =  curr[0];

                if(vis[u] == 0){
                    vis[u] = 1;
                    q.add(u);
                }
            }
        }
        return (vis[dest] == 1);
    }
}