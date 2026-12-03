class Solution {
    public int maxWidthRamp(int[] nums) {
        int n = nums.length;
        int[] stack = new int[n];
        int top = 0;
        for (int i = 0; i < n; i++) {
            if (top == 0 || nums[i] < nums[stack[top - 1]]) {
                stack[top++] = i;
            }
        }
        int max = 0;
        for (int j = n - 1; j >= 0 && top > 0; j--) {
            while (top > 0 && nums[stack[top - 1]] <= nums[j]) {
                max = Math.max(max, j - stack[--top]);
            }
        }
        return max;
    }
}