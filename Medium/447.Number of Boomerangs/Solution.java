class Solution {
    public int numberOfBoomerangs(int[][] points) {
        int res = 0;
        int n = points.length;
        java.util.HashMap<Integer, Integer> map = new java.util.HashMap<>();
        for (int i = 0; i < n; i++) {
            map.clear();
            for (int j = 0; j < n; j++) {
                if (i == j) continue;
                int dx = points[i][0] - points[j][0];
                int dy = points[i][1] - points[j][1];
                int d = dx * dx + dy * dy;
                int c = map.merge(d, 1, Integer::sum);
                res += 2 * (c - 1);
            }
        }
        return res;
    }
}