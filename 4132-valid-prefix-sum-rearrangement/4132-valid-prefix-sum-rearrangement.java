class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        long sum  = 0;
        for(int i = 0;i<nums.length;i++){
            sum += nums[i];
        }
        if(sum == k) return new int[]{};

        Arrays.sort(nums);
        sum = 0;
        for(int i = 0;i<nums.length;i++){
            sum += nums[i];
            if(sum == k){
                if(nums[nums.length-1] > nums[i]){
                    int temp = nums[i];
                    nums[i] = nums[nums.length-1];
                    nums[nums.length-1] = temp;
                }else{
                    int p = i-1;
                    while(p >= 0 && nums[p] == nums[i]){
                        p--;
                    }
                    if(p < 0) return new int[]{};
                    if(i+1 < nums.length){
                     int temp = nums[i+1];
                    nums[i+1] = nums[p];
                    nums[p] = temp;
                    }
                }
            }
        }
        return nums;
    }
}