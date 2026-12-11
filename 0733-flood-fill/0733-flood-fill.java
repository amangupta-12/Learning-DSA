class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        Queue<int[]> q = new LinkedList<>();

        int orgColor = image[sr][sc];

        if(orgColor == color) return image;

        q.add(new int[]{sr,sc});
        image[sr][sc] = color;

        int[] dirx = {0,0,-1,1};
        int[] diry = {-1,1,0,0};
        while(!q.isEmpty()){
            int n = q.size();

            while(n-- >0){
                int[] curr = q.poll();
                
                for(int i = 0;i<4;i++){
                    int x = curr[0] + dirx[i];
                    int y = curr[1] + diry[i];

            if(x < 0 || y < 0 || x >= image.length || y >= image[0].length) continue;
                 if(image[x][y] == orgColor){
                    image[x][y] = color;
                    q.add(new int[]{x,y});
                }
            }
        }
    }
    return image;
}
}