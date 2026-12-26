class Solution {

    List<List<Integer>> res = new ArrayList<>();
    int timer = 0;

    void solve(int node, List<List<Integer>> connections, int[] vis, int[] dt, int[] low, int par) {
        vis[node] = 1;
        dt[node] = low[node] = ++timer;
        for (int i : connections.get(node)) {
            if (vis[i] == 0) {
                solve(i, connections, vis, dt, low, node);

                low[node] = Math.min(low[node], low[i]);

                if (low[i] > dt[node]) {
                    res.add(Arrays.asList(node, i));
                }
            } else if (i != par) {
                low[node] = Math.min(low[node], dt[i]);
            }
        }
    }

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        int[] vis = new int[n];
        int[] dt = new int[n];
        int[] low = new int[n];

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < connections.size(); i++) {
            adj.get(connections.get(i).get(0)).add(connections.get(i).get(1));
            adj.get(connections.get(i).get(1)).add(connections.get(i).get(0));

        }

        solve(0, adj, vis, dt, low, -1);
        return res;
    }
}