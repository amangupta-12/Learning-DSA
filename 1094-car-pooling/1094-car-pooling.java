class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        TreeMap<Integer,Integer> map = new TreeMap<>();

        for(int i=0;i<trips.length;i++){
            if(map.containsKey(trips[i][1])){
                map.put(trips[i][1],map.get(trips[i][1])+trips[i][0]);
            }else{
            map.put(trips[i][1],trips[i][0]);
            }

           if(map.containsKey(trips[i][2])){
               map.put(trips[i][2],map.get(trips[i][2])-trips[i][0]);
            }else{
            map.put(trips[i][2],-trips[i][0]);
            }
        }

        int cap = 0;
        for(int val : map.values()){
            cap += val;
            if(cap > capacity){
                return false;
            }
        }
        return true;
    }
}