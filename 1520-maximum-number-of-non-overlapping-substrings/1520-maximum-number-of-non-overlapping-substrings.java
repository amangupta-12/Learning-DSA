class Solution {
    public List<String> maxNumOfSubstrings(String s) {
        List<String> list = new ArrayList<>();

        int[] st = new int[26];
        int[] end = new int[26];
        Arrays.fill(st,-1);

        for(int i=0;i<s.length();i++){
            int idx = s.charAt(i)-'a';
            if(st[idx] == -1){
                st[idx] = i;
            }
            end[idx] = i;
        }
        boolean[] notValid = new boolean[26];
        for(int c = 0; c<26;c++){
            if(st[c] == -1) continue;

            for(int i = st[c];i<end[c];i++){
                if(st[s.charAt(i)-'a'] < st[c]){
                    notValid[c] = true;
                    break;
                }
                end[c] = Math.max(end[c],end[s.charAt(i)-'a']);
            }
        }
        int ls = Integer.MAX_VALUE;
        for(int i = s.length()-1;i >= 0;i--){
             int idx = s.charAt(i)-'a';
             if(notValid[idx]) continue;
            
            if(i == st[idx]){
                if(ls > end[idx]){
                String str = s.substring(st[idx],end[idx]+1);
                list.add(str);
                ls = end[idx];
                }
            }
        }
        return list;
    }
}