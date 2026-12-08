class Solution {
    public int minimumBuckets(String s) {
        StringBuilder sb = new StringBuilder(s);
        int food = 0;
        if(s.length() == 1){
            if(s.charAt(0) == 'H') return -1;

        }
            if(s.charAt(0) == 'H' && s.charAt(1) == '.'){
                food++;
                sb.setCharAt(1,'C');
            }
            if(s.charAt(0) == 'H' && s.charAt(1) == 'H') return -1;
        for(int i = 1;i<s.length();i++){
            if(sb.charAt(i) == 'H'){
                if(i+1 < s.length()){
                if(sb.charAt(i-1) =='.' && sb.charAt(i+1) == '.'){
                    food++;
                    sb.setCharAt(i+1,'C');
                }else if(sb.charAt(i-1) == '.' && sb.charAt(i+1) == 'H'){
                    food++;
                    sb.setCharAt(i-1,'C');
                }else if(sb.charAt(i-1)=='H' && sb.charAt(i+1) == 'H'){
                    return -1;
                }else if(sb.charAt(i-1) == 'H' && sb.charAt(i+1) == '.'){
                    food++;
                    sb.setCharAt(i+1,'C');
                }
            }else{
                if(sb.charAt(i-1) == '.'){
                    food++;
                }else if(sb.charAt(i-1) == 'H'){
                    return -1;
                }
            }
        }
    }
    return food;
}
}