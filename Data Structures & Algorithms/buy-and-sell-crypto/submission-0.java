class Solution {
    public int maxProfit(int[] prices) {
          
          int n = prices.length;        // [1,1,5,6,7,10]
          int i=0;
          int j=0;
          int maxprofit = 0;
          while(j<n) {
              if(prices[i] < prices[j]) {
                int profit = prices[j] - prices[i];
                maxprofit = Math.max(profit,maxprofit);
              } else {
                i=j;
              }
             j++;
          }
          return maxprofit;
    }
}
