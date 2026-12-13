class Solution {
    public int[] findOrder(int n, int[][] pre) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0;i<pre.length;i++){
            adj.get(pre[i][1]).add(pre[i][0]);
        }
        int[] inDegree = new int[n];

        for(int i = 0;i<n;i++){
            for(int j : adj.get(i)){
                inDegree[j]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i = 0;i<n;i++){
            if(inDegree[i] == 0){
                q.add(i);
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();
        while(!q.isEmpty()){
            int val = q.poll();
            ans.add(val);
            for(int i : adj.get(val)){
                inDegree[i]--;

                if(inDegree[i] == 0) q.add(i);
            }
        }
        if(ans.size() != n) return new int[]{};
        
        int[] answer = new int[ans.size()];
        for(int i=0;i<ans.size();i++){
            answer[i] = ans.get(i);
        }

        return answer;
    }
}