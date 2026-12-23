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