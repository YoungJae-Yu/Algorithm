import java.util.*;

class Solution {
    public String replaceWords(List<String> dictionary, String sentence) {
        int[][] next = new int[100001][];
        boolean[] end = new boolean[100001];
        int cnt = 1;
        next[0] = new int[26];
        for (String r : dictionary) {
            int node = 0;
            for (int i = 0; i < r.length(); i++) {
                int c = r.charAt(i) - 'a';
                if (next[node][c] == 0) {
                    next[cnt] = new int[26];
                    next[node][c] = cnt++;
                }
                node = next[node][c];
                if (end[node]) break;
            }
            end[node] = true;
        }
        StringBuilder sb = new StringBuilder();
        int n = sentence.length();
        int i = 0;
        while (i < n) {
            int j = i;
            while (j < n && sentence.charAt(j) != ' ') j++;
            int node = 0;
            int len = j - i;
            for (int k = i; k < j; k++) {
                int c = sentence.charAt(k) - 'a';
                int nx = next[node][c];
                if (nx == 0) break;
                node = nx;
                if (end[node]) {
                    len = k - i + 1;
                    break;
                }
            }
            if (sb.length() > 0) sb.append(' ');
            sb.append(sentence, i, i + len);
            i = j + 1;
        }
        return sb.toString();
    }
}