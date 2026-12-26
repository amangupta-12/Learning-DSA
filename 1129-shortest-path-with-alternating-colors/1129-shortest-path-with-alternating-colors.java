class Pair {
    int node;
    int len;
    int color;

    Pair(int node, int len, int color) {
        this.node = node;
        this.len = len;
        this.color = color;
    }
}

class Solution {
    public int[] shortestAlternatingPaths(int n, int[][] redEdges, int[][] blueEdges) {
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for(int i = 0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        int[][] vis = new int[n][2];
        int[] ans = new int[n];
        Arrays.fill(ans , -1);

        for(int i = 0;i<redEdges.length;i++){
            int u = redEdges[i][0];
            int v = redEdges[i][1];
            adj.get(u).add(new int[]{v , 1});
        }
         for(int i = 0;i<blueEdges.length;i++){
            int u = blueEdges[i][0];
            int v = blueEdges[i][1];
            adj.get(u).add(new int[]{v , 0});
        }

        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(0,0,-1));
        vis[0][0] = 1;
        vis[0][1] = 1;
        ans[0] = 0;
        while(!q.isEmpty()){
            Pair curr = q.poll();
            int node = curr.node;
            int len = curr.len;
            int color = curr.color;

            for(int[] i : adj.get(node)){
                int u = i[0];
                int currColor = i[1];

                boolean valid = (color == -1) ? true : false;
               
                if(color != currColor) valid = true;

                if(valid){
                    if(currColor == 1 && vis[u][1] == 0){
                        vis[u][1] = 1;
                    }else if(currColor == 0 && vis[u][0] == 0){ 
                        vis[u][0] = 1;
                    }else{
                        continue;
                    }
                    if(ans[u] == -1  || ans[u] >  len + 1){
                    ans[u] = len+1;
                    }
                     q.add(new Pair(u, len+1, currColor));
                }
            }
        }

        return ans;
    }
}