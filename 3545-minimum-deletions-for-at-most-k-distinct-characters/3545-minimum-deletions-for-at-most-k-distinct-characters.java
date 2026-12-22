class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for(int i=0;i<s.length();i++){
            int ch = s.charAt(i)-'a';
            freq[ch]++;
        }

        Arrays.sort(freq);
        int distinct = 0;
        for(int x : freq){
            if(x != 0){
                distinct++;
            }
        }
        if(distinct <= k) return 0;
        int del = 0;
        for(int i = 0;i<freq.length;i++){
        if(distinct > k && freq[i] != 0){
                del += freq[i];
                distinct--;
            }
        }
        return del;
    }
}