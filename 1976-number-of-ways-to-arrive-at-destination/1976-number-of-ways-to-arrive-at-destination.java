
class Solution {
    public int countPaths(int n, int[][] roads) {

        int mod = 1000000007;

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[1], b[1])
        );

        ArrayList<ArrayList<long[]>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < roads.length; i++) {

            int u = roads[i][0];
            int v = roads[i][1];
            int wt = roads[i][2];

            adj.get(u).add(new long[]{v, wt});
            adj.get(v).add(new long[]{u, wt});
        }

        long[] dist = new long[n];
        long[] ways = new long[n];

        Arrays.fill(dist, Long.MAX_VALUE);

        dist[0] = 0;
        ways[0] = 1;

        pq.add(new long[]{0, 0});

        while (!pq.isEmpty()) {

            long[] curr = pq.poll();

            int node = (int) curr[0];
            long cost = curr[1];

            if (cost > dist[node]) continue;

            for (long[] edge : adj.get(node)) {

                int v = (int) edge[0];
                long wt = edge[1];

                if (dist[v] > cost + wt) {

                    dist[v] = cost + wt;
                    ways[v] = ways[node];

                    pq.add(new long[]{v, dist[v]});

                } else if (dist[v] == cost + wt) {

                    ways[v] = (ways[v] + ways[node]) % mod;
                }
            }
        }

        return (int) ways[n - 1];
    }
}
