class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int [] prefixMin = new int [n];
        prefixMin[0] = prices[0];
        
        for(int i = 1; i < n; i++){
            prefixMin[i] = Math.min(prefixMin[i-1] , prices[i]);
        }

        int ans = 0;
        for(int i = 0 ; i < n; i++){
            ans = Math.max(ans, prices[i] - prefixMin[i]);
        }
        return ans;
    }
}