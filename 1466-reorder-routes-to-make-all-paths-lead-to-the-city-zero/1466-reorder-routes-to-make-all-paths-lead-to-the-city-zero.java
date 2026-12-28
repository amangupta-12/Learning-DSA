class Solution {
    int count = 0;
     void dfs(int node , int[] vis , ArrayList<ArrayList<int[]>> adj ){
        vis[node] = 1;

        for(int[] curr : adj.get(node)){
            int v = curr[0];
            int path = curr[1];

            if(vis[v] == 1) continue;
            
            count  += (path == 0) ? 0 : 1;

            dfs(v , vis , adj);
        }
    }
    public int minReorder(int n, int[][] connections) {
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for(int i = 0;i<n;i++){
            adj.add(new ArrayList<>());
        }   

        for(int i = 0;i<connections.length;i++){
            int u = connections[i][0];
            int v = connections[i][1];

            adj.get(u).add(new int[]{v,1});
            adj.get(v).add(new int[]{u,0});
        }

        int[] vis =  new int[n];

        dfs(0 , vis , adj );
        
        return count;
    }
}