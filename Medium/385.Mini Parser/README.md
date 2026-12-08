# 385. Mini Parser

https://leetcode.com/problems/mini-parser/

Given a string s represents the serialization of a nested list, implement a parser to deserialize it and return the deserialized NestedInteger.

Each element is either an integer or a list whose elements may also be integers or other lists.

 
Example 1:

Input: s = &quot;324&quot;
Output: 324
Explanation: You should return a NestedInteger object which contains a single integer 324.

Example 2:

Input: s = &quot;[123,[456,[789]]]&quot;
Output: [123,[456,[789]]]
Explanation: Return a NestedInteger object containing a nested list with 2 elements:
1. An integer containing value 123.
2. A nested list containing two elements:
    i.  An integer containing value 456.
    ii. A nested list with one element:
         a. An integer containing value 789

 
Constraints:

	1 <= s.length <= 5 * 104
	s consists of digits, square brackets &quot;[]&quot;, negative sign &#39;-&#39;, and commas &#39;,&#39;.
	s is the serialization of valid NestedInteger.
	All the values in the input are in the range [-106, 106].

```java
class Solution {
    public NestedInteger deserialize(String s) {
        if (s.charAt(0) != '[') {
            return new NestedInteger(Integer.parseInt(s));
        }
        java.util.ArrayDeque<NestedInteger> stack = new java.util.ArrayDeque<>();
        NestedInteger result = null;
        int n = s.length();
        int i = 0;
        while (i < n) {
            char c = s.charAt(i);
            if (c == '[') {
                stack.push(new NestedInteger());
                i++;
            } else if (c == ']') {
                NestedInteger done = stack.pop();
                if (stack.isEmpty()) {
                    result = done;
                } else {
                    stack.peek().add(done);
                }
                i++;
            } else if (c == ',') {
                i++;
            } else {
                int j = i;
                if (c == '-') j++;
                while (j < n && Character.isDigit(s.charAt(j))) j++;
                stack.peek().add(new NestedInteger(Integer.parseInt(s.substring(i, j))));
                i = j;
            }
        }
        return result;
    }
}
```
