class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(s);

        int i = 1;
        while (sb.length() > 1 && i < sb.length()) {
            int one = sb.charAt(i - 1) - 'a';
            int two = sb.charAt(i) - 'a';

            if ((one - two + 26) % 26 == 25  || (one - two + 26) % 26 == 1) {
                sb.delete(i - 1, i + 1);
                if (i > 1)
                    i--;
            } else {
                i++;
            }

        }

        return sb.toString();
    }
}