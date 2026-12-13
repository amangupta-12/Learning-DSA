class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int[] degree = new int[n];
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0;i<n;i++){
            for(int j : graph[i]){
                adj.get(j).add(i);
                degree[i]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        List<Integer> ans = new ArrayList<>();

        for(int i = 0;i<n;i++){
            if(degree[i] == 0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int val = q.poll();
            ans.add(val);
            for(int i : adj.get(val)){
                degree[i]--;
                if(degree[i] == 0){
                    q.add(i);
                }
            }
        }
        Collections.sort(ans);
        return ans;
    }
}