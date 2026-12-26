class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        List<Integer> list = new ArrayList<>();
        int[] freq = new int[101];

        for(int x : bulbs){
            freq[x]++;
        }
        
        for(int i=0;i<freq.length;i++){
            if(freq[i] % 2 == 1){
                list.add(i);
            }
        }
        Collections.sort(list);

        return list;
    }
}