class Solution {

    void dfs(int node ,ArrayList<ArrayList<Integer>> adjList , int[] vis){
        vis[node] = 1;
        for(int i : adjList.get(node)){
            if(vis[i] == 0){
                dfs(i,adjList,vis);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int m = isConnected[0].length;

        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();

        for(int i = 0;i<n;i++){
            adjList.add(new ArrayList<Integer>());
        } 

        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(isConnected[i][j] == 1 && i != j){
                    adjList.get(i).add(j);
                    adjList.get(j).add(i);
                }
            }
        }

        int[] vis = new int[n];
        int count = 0;
        for(int i=0;i<n;i++){
            if(vis[i] == 0){
                count++;
                dfs(i,adjList,vis);
            }
        }
        return count;
    }
}