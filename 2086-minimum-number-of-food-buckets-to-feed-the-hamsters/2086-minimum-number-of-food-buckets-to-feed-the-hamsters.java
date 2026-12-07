class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char hams[] = hamsters.toCharArray();
        int food = 0;
        int i = 0;

        while (i < n) {
            if (hams[i] == '.') {
                i++;
                continue;
            }

            if (i < n - 1 && hams[i+1] == '.') {
                if (i == 0 || (i > 0 && hams[i-1] != 'F')) {
                    hams[i+1] = 'F';
                    food++;
                    i += 3;
                }
                else {
                    i++;
                }
            }
            else if (i > 0 && hams[i-1] == '.') {
                hams[i-1] = 'F';
                food++;
                i++;
            }
            else {
                return -1;
            }
        }

        return food;
    }
}