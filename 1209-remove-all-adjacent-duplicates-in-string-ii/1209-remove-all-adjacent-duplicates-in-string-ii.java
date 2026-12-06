class Solution {
    public String removeDuplicates(String s, int k) {
        int n = s.length();
        StringBuilder sb = new StringBuilder(n);
        int[] count = new int[n];

        for (int i = 0; i < n; i++) {
            char curr = s.charAt(i);
            int idx = sb.length();
            sb.append(curr);

            if (idx > 0 && sb.charAt(idx - 1) == curr) {
                count[idx] = count[idx - 1] + 1;
            } else {
                count[idx] = 1;
            }

            if (count[idx] == k) {
                sb.setLength(idx + 1 - k);
            }
        }

        return sb.toString();
    }
}