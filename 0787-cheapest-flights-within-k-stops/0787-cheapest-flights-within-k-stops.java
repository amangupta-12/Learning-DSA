class Pair{
    int steps;
    int node;
    int cost;

    Pair(int steps , int node , int cost){
        this.cost = cost;
        this.node = node;
        this.steps = steps;
    }
}
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        Queue<Pair> q = new LinkedList<Pair>();
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0;i<flights.length;i++){
            int u = flights[i][0];
            int v = flights[i][1];
            int wt = flights[i][2];
            adj.get(u).add(new int[]{v,wt});
        }

        int[] dist = new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);

        q.add(new Pair(0,src,0));
        dist[src] = 0;

        while(!q.isEmpty()){
            Pair curr = q.poll();

            int cost = curr.cost;
            int node = curr.node;
            int steps = curr.steps;

            if(steps > k) continue;
            for(int i=0;i<adj.get(node).size();i++){
                int v = adj.get(node).get(i)[0];
                int wt = adj.get(node).get(i)[1];

                if(dist[v] > cost + wt && steps <= k){
                    dist[v] = cost + wt;
                    
                    q.add(new Pair(steps+1,v,dist[v]));
                }

            }
        }
        if(dist[dst] != Integer.MAX_VALUE) return dist[dst];
        return -1;
    }
}