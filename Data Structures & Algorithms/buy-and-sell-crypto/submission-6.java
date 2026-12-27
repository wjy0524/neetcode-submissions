class Solution {
    public int maxProfit(int[] prices) {
        int mxProfit = 0;

        int buyDay = 0;
        int sellDay = 1;

        //one rule: buyDay should be before the sellDay

        while(sellDay < prices.length){
            int profit = prices[sellDay] - prices[buyDay];
            if(profit > 0){
                mxProfit = Math.max(mxProfit, profit);
            }else{
                buyDay = sellDay;
            }
            sellDay++;
        }

        return mxProfit;

    }
}
