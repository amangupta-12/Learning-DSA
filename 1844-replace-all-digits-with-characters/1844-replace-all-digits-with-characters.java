class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);

        for(int i = 0;i<sb.length()-1;i+=2){
            sb.setCharAt(i+1,((char)(((sb.charAt(i)-'a')+((sb.charAt(i+1)-'0')))+'a')));
        }

        return sb.toString();
    }
}