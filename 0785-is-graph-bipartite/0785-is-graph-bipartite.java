class Pair{
    int val;
    int parent;
    int color;

    Pair(int val , int parent , int color){
        this.val = val;
        this.parent = parent;
        this.color = color;
    }
}
class Solution {

    boolean bfs(int node , int[][] graph , int[] vis){
        Queue<Pair> q = new LinkedList<>();

        q.add(new Pair(node,-1,0));
        vis[node] = 0;
        while(!q.isEmpty()){
           Pair curr = q.poll();
           int val = curr.val;
           int parent = curr.parent;
           int color = curr.color;
        for(int i : graph[val]){
            if(vis[i] == -1){
                int clr = (color == 0) ? 1 : 0;
                q.add(new Pair(i,val,clr));
                vis[i] = clr;
            }else if(parent != i && vis[i] == color){
                return false;
            }
        }
    }
    return true;
    }
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] vis = new int[n];
        Arrays.fill(vis,-1);

        for(int i = 0 ; i < n ;i++){
            if(vis[i] == -1){
                if(!bfs(i , graph , vis)) return false;
            }
        }
    
    return true;
}
}