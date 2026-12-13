class Solution {
    public int maxProduct(int[] nums) {
        int max = nums[0], min = nums[0], res = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int n = nums[i];
            int a = max * n, b = min * n;
            max = Math.max(n, Math.max(a, b));
            min = Math.min(n, Math.min(a, b));
            res = Math.max(res, max);
        }
        return res;
    }
}