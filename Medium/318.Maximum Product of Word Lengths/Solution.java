class Solution {
    public int maxProduct(String[] words) {
        int n = words.length;
        int[] mask = new int[n];
        int[] len = new int[n];
        for (int i = 0; i < n; i++) {
            String w = words[i];
            len[i] = w.length();
            int m = 0;
            for (int k = 0; k < w.length(); k++) {
                m |= 1 << (w.charAt(k) - 'a');
            }
            mask[i] = m;
        }
        int best = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if ((mask[i] & mask[j]) == 0) {
                    int p = len[i] * len[j];
                    if (p > best) best = p;
                }
            }
        }
        return best;
    }
}