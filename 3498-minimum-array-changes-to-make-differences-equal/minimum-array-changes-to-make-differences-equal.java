class Solution {
    public int minChanges(int[] nums, int k) {
        int n = nums.length;
        int[] diff = new int[k+2];
        for(int i = 0; i < n/2 ; i++)
        {
            int x = Math.min(nums[i], nums[n - i - 1]);
            int y = Math.max(nums[i], nums[n - i - 1]);
            int limit = Math.max(y, k - x);
            int d = y - x;
            diff[0] += 1;
            diff[d] -= 1;
            diff[d + 1] += 1;
            diff[limit + 1] +=1;
        }
        int ans = n;
        int changes = 0;
        for(int i = 0; i <= k; i++)
        {
            changes += diff[i];
            ans = Math.min(ans, changes);
        }
        return ans;
    }
}