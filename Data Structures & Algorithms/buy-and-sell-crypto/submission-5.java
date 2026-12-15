class Solution {
    public int maxProfit(int[] prices) {
        int buy = prices[0];

        int curr = 0;

        int profit = 0;

        while (curr < prices.length) {
            if (prices[curr] < buy) {
                buy = prices[curr];
            }

            if (profit < (prices[curr] - buy)) {
                profit = prices[curr] - buy;
            }

            System.out.println(profit);
            curr++;
        }

        return profit;
    }
}

// the nigga redo 
// we need to find the max difference from memory so maybe do it like this have 2 variables and check if the number is greater or lower for each.
