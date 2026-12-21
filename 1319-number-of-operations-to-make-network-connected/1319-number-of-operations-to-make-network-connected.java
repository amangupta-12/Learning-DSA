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
    public int makeConnected(int n, int[][] connections) {
        DSU  dsu = new DSU(n);
        int extra = 0;
        for(int i=0;i<connections.length;i++){
            int u = connections[i][0];
            int v = connections[i][1];
            
             if(dsu.find(u) == dsu.find(v)){
                extra++;
                continue;
             }
            dsu.UnionByrank(u,v);
            }

            int compo = 0;
            for(int i=0;i<n;i++){
                if(i == dsu.parent.get(i)){
                    compo++;
                }
            }

            if(extra >= compo-1) return compo-1;

            return -1;
        }
    }
