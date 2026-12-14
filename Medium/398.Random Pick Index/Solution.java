import java.util.*;

class Solution {

    private final Map<Integer, int[]> map = new HashMap<>();
    private final Random rnd = new Random();

    public Solution(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int n : nums) {
            counts.merge(n, 1, Integer::sum);
        }
        for (Map.Entry<Integer, Integer> e : counts.entrySet()) {
            map.put(e.getKey(), new int[e.getValue()]);
        }
        Map<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int p = pos.merge(nums[i], 1, Integer::sum) - 1;
            map.get(nums[i])[p] = i;
        }
    }

    public int pick(int target) {
        int[] idx = map.get(target);
        return idx[rnd.nextInt(idx.length)];
    }
}