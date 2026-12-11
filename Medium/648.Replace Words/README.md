# 648. Replace Words

https://leetcode.com/problems/replace-words/

In English, we have a concept called root, which can be followed by some other word to form another longer word - let&#39;s call this word derivative. For example, when the root &quot;help&quot; is followed by the word &quot;ful&quot;, we can form a derivative &quot;helpful&quot;.

Given a dictionary consisting of many roots and a sentence consisting of words separated by spaces, replace all the derivatives in the sentence with the root forming it. If a derivative can be replaced by more than one root, replace it with the root that has the shortest length.

Return the sentence after the replacement.

 
Example 1:

Input: dictionary = [&quot;cat&quot;,&quot;bat&quot;,&quot;rat&quot;], sentence = &quot;the cattle was rattled by the battery&quot;
Output: &quot;the cat was rat by the bat&quot;

Example 2:

Input: dictionary = [&quot;a&quot;,&quot;b&quot;,&quot;c&quot;], sentence = &quot;aadsfasf absbs bbab cadsfafs&quot;
Output: &quot;a a b c&quot;

 
Constraints:

	1 <= dictionary.length <= 1000
	1 <= dictionary[i].length <= 100
	dictionary[i] consists of only lower-case letters.
	1 <= sentence.length <= 106
	sentence consists of only lower-case letters and spaces.
	The number of words in sentence is in the range [1, 1000]
	The length of each word in sentence is in the range [1, 1000]
	Every two consecutive words in sentence will be separated by exactly one space.
	sentence does not have leading or trailing spaces.

```java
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
```
