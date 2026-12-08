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