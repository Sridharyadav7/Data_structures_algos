class Solution {
    public int minimumLength(String s) {
        int len = s.length();
        int l = 0;
        int r = len - 1;

        while (l < r) {
            int left = s.charAt(l);
            int right = s.charAt(r);

            if (left != right) {
                break;
            }

            while (l < r && s.charAt(l) == left) {
                l++;
            }

            while (r >= l && s.charAt(r) == right) {
                r--;
            }
        }

        if (l > r) {
            return 0;
        }

        return r - l + 1;
    }
}