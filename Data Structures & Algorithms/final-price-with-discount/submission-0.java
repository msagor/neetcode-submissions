//leetcode 1475
//from chatgpt
//hard ot underatand, why will the new sale price be old - new price and not the new price itself

class Solution {
    public int[] finalPrices(int[] prices) {

        // first, create a dp array
        int[] dp = new int[prices.length];

        // second, create a stack
        Stack<Integer> stack = new Stack<>();

        // third, run loop from end to start
        for (int i = prices.length - 1; i >= 0; i--) {

            // remove elements greater than current price
            while (!stack.isEmpty() && stack.peek() > prices[i]) {
                stack.pop();
            }

            // if stack is not empty, apply discount
            if (!stack.isEmpty()) {
                dp[i] = prices[i] - stack.peek();
            } else {
                dp[i] = prices[i];
            }

            // push current price
            stack.push(prices[i]);
        }

        return dp;
    }
}
