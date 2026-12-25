class Solution {

    boolean helper(long mid , int[] nums , int th){
        long total = 0;
        for(int i=0;i<nums.length;i++){
            total += (nums[i] + mid - 1) / mid;

            if(total > th) return false;
        }
     return true;   
    }
    public int smallestDivisor(int[] nums, int threshold) {
        
        int max = 0;
        for(int x : nums){
            max = Math.max(max ,x);
        }
        long low = 1;
        long high = (long) max;

        long ans = 0;
        while(low <= high){
            long mid = low + (high - low) / 2;

            if(helper(mid , nums , threshold)){
                ans = mid;
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return (int) ans;
    }
}