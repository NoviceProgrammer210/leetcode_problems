public class bestTimeStock {

    // Time Complexity O(n) and Space Complexity O(1)
    public static int bruteForce(int[] prices) {
        int buy = prices[0];
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            buy = Math.min(buy, prices[i]);
            profit = Math.max(profit, prices[i] - buy);
        }
        return profit;
    }

    public static void main(String[] args) {
        IO.println("Best Profit : " + bruteForce(new int[] { 5 }));
    }
}
