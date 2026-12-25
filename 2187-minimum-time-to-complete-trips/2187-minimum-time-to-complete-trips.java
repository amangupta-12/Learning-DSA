class Solution {

    boolean helper(long mid , int[] time , int totalTrips){
        long trips = 0;
        for(int i=0;i<time.length;i++){
            trips += mid / time[i];
            if(trips >= totalTrips) return true;
        }
        return false;
    }
    public long minimumTime(int[] time, int totalTrips) {
        int n = time.length;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for(int x : time){
            min = Math.min(min , x);
        }

        long low = 1;
        long high = (long) min * totalTrips;
        long ans = 0;
        while(low <= high){
            long mid = low + (high - low) / 2;

            if(helper(mid, time , totalTrips)){
                ans = mid;
                high = mid-1;
            }else{
                low = mid + 1;
            }
        }
        return ans;
    }
}