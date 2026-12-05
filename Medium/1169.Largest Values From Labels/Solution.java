import java.util.*;

class Solution {
    public int largestValsFromLabels(int[] values, int[] labels, int numWanted, int useLimit) {
        int n = values.length;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> values[b] - values[a]);
        int[] cnt = new int[20001];
        int sum = 0, taken = 0;
        for (int k = 0; k < n && taken < numWanted; k++) {
            int i = idx[k];
            if (cnt[labels[i]] < useLimit) {
                cnt[labels[i]]++;
                sum += values[i];
                taken++;
            }
        }
        return sum;
    }
}