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
    public void UnionByrank(int x , int y){
        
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
        public int findCircleNum(int[][] isConnected) {
            DSU dsu = new DSU(isConnected.length);

            for(int i=0;i<isConnected.length;i++){
                for(int j=0;j<isConnected[0].length;j++){
                    if(isConnected[i][j] == 1){
                        dsu.UnionByrank(i,j);
                    }
                }
            }

            int count = 0;
            for(int i=0;i<isConnected.length;i++){
                if(i == dsu.parent.get(i)){
                    count++;
                }
            }
        return count;
    }
}