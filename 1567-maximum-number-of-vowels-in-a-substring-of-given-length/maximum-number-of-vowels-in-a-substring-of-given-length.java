class Solution {
    public int maxVowels(String s, int k) {
        int n = s.length();
        int left = 0;
        int right = 0;
        int max = 0;
        int count = 0;

        while (right < n) {
            char ch = s.charAt(right);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }

            if ((right - left + 1) > k) {

                char remove = s.charAt(left);

                if (remove == 'a' || remove == 'e' || remove == 'i' ||
                 remove == 'o' || remove == 'u') {
                    count--;
                }

                left++;

            }
            if ((right - left + 1) == k) {
                max = Math.max(count, max);

            }
         right++;
        }
        return max;

    }
}