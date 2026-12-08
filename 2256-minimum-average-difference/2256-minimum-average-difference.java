
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long[] pre = new long[n];
        pre[0] = nums[0];

        for(int i = 1; i < n; i++) {
            pre[i] = nums[i] + pre[i-1];
        }

        long min = Long.MAX_VALUE;
        int ans = 0;

        for(int i = 0; i < n; i++) {

            long start = pre[i] / (i + 1);

            long end = 0;

            if(i != n-1) {
                end = (pre[n-1] - pre[i]) / (n-i-1);
            }

            long diff = Math.abs(start - end);

            if(diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}
