class DSU{
    List<Integer> rank = new ArrayList<>();
    List<Integer> parent = new ArrayList<>();
    
    public DSU(int n){
        for(int i=0;i<n;i++){
            rank.add(0);
            parent.add(i);
        }
    }
    
    public int find(int node){
        if(node == parent.get(node)) return node;
            
        int val =  find(parent.get(node));
        parent.set(node,val);
        return val;
    }
    
    public void unionByRank(int x , int y){
        
        int ulpx = find(x);
        int ulpy = find(y);
        
        if(ulpx == ulpy) return;
        
        if(rank.get(ulpx) < rank.get(ulpy)){
            parent.set(ulpx,ulpy);
        }else if(rank.get(ulpx) > rank.get(ulpy)){
            parent.set(ulpy,ulpx);
        }else{
            parent.set(ulpy,ulpx);
            int rankx = rank.get(ulpx);
            rank.set(ulpx,rankx + 1);
        }
        
    }
    
}

class Solution {
    public int removeStones(int[][] stones) {
        int maxRow = 0;
        int maxCol = 0;
        for(int i=0;i < stones.length;i++){
            maxRow = Math.max(maxRow , stones[i][0]);
            maxCol = Math.max(maxCol , stones[i][1]);
        }

        DSU ds = new DSU(maxRow + maxCol+2);
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<stones.length;i++){
            int nodeRow = stones[i][0];
            int nodeCol = stones[i][1] + maxRow + 1;
            ds.unionByRank(nodeRow , nodeCol);
            map.put(nodeRow , 1);
            map.put(nodeCol , 1);
        }
        int count = 0;
        for(Map.Entry<Integer,Integer> it : map.entrySet()){
            if(it.getKey() == (ds.find(it.getKey()))){
                count++;
            }
        }

        return stones.length - count;
    }
}