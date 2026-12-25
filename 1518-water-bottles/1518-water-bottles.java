class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        
        int bottle = numBottles;
        int ans = bottle;
        while(bottle >= numExchange){
            int rem = bottle / numExchange;
            bottle =  bottle % numExchange;
            bottle +=  rem;
            ans = ans + rem;
        }
        return ans;
    }
}