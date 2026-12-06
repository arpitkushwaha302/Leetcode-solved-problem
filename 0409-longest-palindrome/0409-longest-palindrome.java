class Solution {
    public int longestPalindrome(String s) {

        int[] freq = new int[128];

        for (char c : s.toCharArray()) {
            freq[c]++;
        }

        int count = 0;
        boolean odd = false;

        for (int f : freq) {

            count += (f / 2) * 2;

            if (f % 2 == 1) {
                odd = true;
            }
        }

        if (odd) {
            count++;
        }

        return count;
    }
}