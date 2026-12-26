class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int len = bulbs.size();
        boolean bulb[] = new boolean[101];

        for (int i = 0; i < len; i++) {
            int ind = bulbs.get(i);
            bulb[ind] = !bulb[ind];
        }

        List<Integer> res = new ArrayList<>();
        for (int i = 1; i < 101; i++) {
            if (bulb[i]) {
                res.add(i);
            }
        }

        return res;
    }
}