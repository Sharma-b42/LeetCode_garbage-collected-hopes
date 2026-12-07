class Solution {
    public String minRemoveToMakeValid(String s) {
        int n = s.length();
        char[] chars = s.toCharArray();
        int[] stack = new int[n];
        int top = -1;

        for (int i = 0; i < n; i++) {
            if (chars[i] == '(') {
                stack[++top] = i;
            } else if (chars[i] == ')') {
                if (top >= 0) {
                    top--;
                } else {
                    chars[i] = '\0';
                }
            }
        }

        while (top >= 0) {
            chars[stack[top--]] = '\0';
        }

        StringBuilder sb = new StringBuilder(n);
        for (char c : chars) {
            if (c != '\0') {
                sb.append(c);
            }
        }

        return sb.toString();
    }
}