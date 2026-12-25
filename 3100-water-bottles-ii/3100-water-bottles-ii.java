class Solution {
    public int maxBottlesDrunk(int numBottles, int numExchange) {
        int bottle = numBottles;
        int ans = bottle;
        while(bottle >= numExchange){
          bottle -= numExchange;
          ans++;
          bottle++;
          numExchange++; 
        }
        return ans;
    }
}