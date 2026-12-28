class Solution {
    public int reachableNodes(int n, int[][] edges, int[] restricted) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i =0;i<edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        HashSet<Integer> restrict = new HashSet<>();

        for(int x : restricted){
            restrict.add(x);
        }
        Queue<Integer> q = new LinkedList<>();

        int[] vis = new int[n];

        vis[0] = 1;
        q.add(0);
        int count = 1;
        while(!q.isEmpty()){
            int curr = q.poll();

            for(int i : adj.get(curr)){
                if(vis[i] == 1 || restrict.contains(i)) continue;

                vis[i] = 1;
                count++;
                q.add(i);
            }
        }
        return count;
    }
}