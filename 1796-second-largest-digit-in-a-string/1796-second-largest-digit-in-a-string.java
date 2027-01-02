class Solution {
    public int secondHighest(String s) {
    
        int lar = -1;
        int sLar = -1;

        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            int val = ch-'0';

            if(Character.isDigit(ch)){
                if(val > lar){
                    sLar = lar;
                    lar = val;
                }else if(val < lar && val > sLar){
                    sLar = val;
                }
            }
        } 
        return sLar;
    }
}