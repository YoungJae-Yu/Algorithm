# 1539. Diagonal Traverse II

https://leetcode.com/problems/diagonal-traverse-ii/

Given a 2D integer array nums, return all elements of nums in diagonal order as shown in the below images.

 
Example 1:

Input: nums = [[1,2,3],[4,5,6],[7,8,9]]
Output: [1,4,2,7,5,3,8,6,9]

Example 2:

Input: nums = [[1,2,3,4,5],[6,7],[8],[9,10,11],[12,13,14,15,16]]
Output: [1,6,2,8,7,3,9,4,12,10,5,13,11,14,15,16]

 
Constraints:

	1 <= nums.length <= 105
	1 <= nums[i].length <= 105
	1 <= sum(nums[i].length) <= 105
	1 <= nums[i][j] <= 105

```java
import java.util.*;

class Solution {
    public int[] findDiagonalOrder(List<List<Integer>> nums) {
        int n = nums.size();
        int total = 0;
        int maxDiag = 0;
        for (int i = 0; i < n; i++) {
            int sz = nums.get(i).size();
            total += sz;
            maxDiag = Math.max(maxDiag, i + sz);
        }
        int[] count = new int[maxDiag + 1];
        for (int i = 0; i < n; i++) {
            int sz = nums.get(i).size();
            for (int j = 0; j < sz; j++) {
                count[i + j + 1]++;
            }
        }
        for (int d = 1; d <= maxDiag; d++) {
            count[d] += count[d - 1];
        }
        int[] res = new int[total];
        for (int i = n - 1; i >= 0; i--) {
            List<Integer> row = nums.get(i);
            int sz = row.size();
            for (int j = 0; j < sz; j++) {
                res[count[i + j]++] = row.get(j);
            }
        }
        return res;
    }
}
```
