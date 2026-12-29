class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int n = s.length();
        int arr[] = new int[n];

        for (int i = 0; i < shifts.length; i++) {
            int l = shifts[i][0];
            int r = shifts[i][1];
            int shift = shifts[i][2];

            if (shift == 1) {
                arr[l] += 1;
                if (r < n - 1) {
                    arr[r+1] -= 1;
                }
            }
            else {
                arr[l] -= 1;
                if (r < n - 1) {
                    arr[r+1] += 1;
                }
            }
        }

        for (int i = 1; i < n; i++) {
            arr[i] += arr[i-1];
        }

        StringBuilder sb = new StringBuilder(s);

        for (int i = 0; i < n; i++) {
            int c = sb.charAt(i);
            sb.setCharAt(i, (char) ('a' + Math.floorMod(c - 'a' + arr[i], 26)));
        }

        return sb.toString();
    }
}