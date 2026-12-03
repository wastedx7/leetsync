class Solution {
    public int buyChoco(int[] prices, int money) {
        Arrays.sort(prices);
        int rem = money;
        rem -= prices[0];
        rem -= prices[1];

        return (rem >= 0) ? rem : money;
    }
}