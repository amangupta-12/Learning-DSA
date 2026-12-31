class Solution {
    public int findCenter(int[][] edges) {
        
          HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 0;i<edges.length;i++){
            int v = edges[i][1];
            int u = edges[i][0];
            map.put(v,map.getOrDefault(v,0)+1);
            map.put(u,map.getOrDefault(u,0)+1);
        }

        for(Map.Entry<Integer,Integer> it : map.entrySet()){
            if(it.getValue() == edges.length){
                return it.getKey();
            }
        }
        return -1;
    }
}