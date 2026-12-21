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
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        HashMap<String,Integer> map = new HashMap<>();
        DSU ds = new DSU(accounts.size());

        for(int i=0;i<accounts.size();i++){
            for(int j=1;j<accounts.get(i).size();j++){
                String email = accounts.get(i).get(j);
                if(!map.containsKey(email)){
                    map.put(accounts.get(i).get(j),i);
                }else{
                    ds.UnionByrank(i,map.get(email));
                }
            }
        }

        List<List<String>> merged= new ArrayList<>();

        for(int i =0;i<accounts.size();i++){
                merged.add(new ArrayList<>());
        }

            for(Map.Entry<String,Integer> entry : map.entrySet()){
                String email = entry.getKey();
                int node = entry.getValue();

                int parent = ds.find(node);

                merged.get(parent).add(email);
            }

        List<List<String>> ans = new ArrayList<>();
            for(int i=0;i<accounts.size();i++){
                if(merged.get(i).size() == 0) continue;

                List<String> temp = new ArrayList<>();
                Collections.sort(merged.get(i));
                temp.add(accounts.get(i).get(0));
                temp.addAll(merged.get(i));

                ans.add(temp);
            }

            return ans;
        }
    }
