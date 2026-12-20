class Pair {
    int cost;
    int node;

    Pair(int cost, int node) {
        this.cost = cost;
        this.node = node;
    }
}

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.cost, b.cost));

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < times.length; i++) {
            adj.get(times[i][0]).add(
                    new int[] { times[i][1], times[i][2] });
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        pq.add(new Pair(0, k));
        dist[k] = 0;
        while (!pq.isEmpty()) {
            Pair curr = pq.poll();
            int cost = curr.cost;
            int node = curr.node;

            if (dist[node] < cost)
                continue;

            for (int i = 0; i < adj.get(node).size(); i++) {
                int u = adj.get(node).get(i)[0];
                int wt = adj.get(node).get(i)[1];

                if (dist[u] > cost + wt) {
                    dist[u] = cost + wt;

                    pq.add(new Pair(dist[u], u));
                }
            }
        }

        int ans = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE)
                return -1;
            ans = Math.max(ans, dist[i]);
        }

        return ans;
    }
}