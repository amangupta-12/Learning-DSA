class Solution {

    public int gcd(int a , int b){
        while( b != 0){
          int rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }
    public int findGCD(int[] nums) {
        
       Arrays.sort(nums);

       int ans = gcd(nums[0],nums[nums.length-1]);

        return ans;
    }
}