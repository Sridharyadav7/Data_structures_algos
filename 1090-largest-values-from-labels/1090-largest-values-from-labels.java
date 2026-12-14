class Solution {
    public int largestValsFromLabels(int[] values, int[] labels, int numWanted, int useLimit) {
        int len = values.length;
        int pairs[][] = new int[len][2];

        for (int i = 0; i < len; i++) {
            pairs[i][0] = values[i];
            pairs[i][1] = labels[i];
        }

        Arrays.sort(pairs, (a, b) -> Integer.compare(b[0], a[0]));

        for (int i = 0; i < len; i++) {
            values[i] = pairs[i][0];
            labels[i] = pairs[i][1];
        }

        int res = 0;
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < len; i++) {

            if (map.getOrDefault(labels[i], 0) < useLimit) {
                map.put(labels[i], map.getOrDefault(labels[i], 0) + 1);
                res += values[i];
                numWanted -= 1;
            }

            if (numWanted == 0) {
                break;
            }
        }

        return res;
    }
}