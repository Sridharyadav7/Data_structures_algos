class Solution {
    public List<List<Integer>> reconstructMatrix(int upper, int lower, int[] colsum) {
        int cols = colsum.length;
        List<List<Integer>> res = new ArrayList<>();
        res.add(new ArrayList<>(Collections.nCopies(cols, -1)));
        res.add(new ArrayList<>(Collections.nCopies(cols, -1)));
        int upperSum = 0;
        int lowerSum = 0;

        for (int i = 0; i < cols; i++) {
            if (colsum[i] == 2) {
                res.get(0).set(i, 1);
                res.get(1).set(i, 1);
                upperSum++;
                lowerSum++;
            }
            else if (colsum[i] == 0) {
                res.get(0).set(i, 0);
                res.get(1).set(i, 0);
            }
        }

        

        for (int i = 0; i < cols; i++) {
            if (colsum[i] == 1) {
                if (upperSum < upper) {
                    res.get(0).set(i, 1);
                    res.get(1).set(i, 0);
                    upperSum++;
                }
                else if (lowerSum < lower) {
                    res.get(1).set(i, 1);
                    res.get(0).set(i, 0);
                    lowerSum++;
                }
                else {
                    return new ArrayList<>();
                }
            }
        }

        if (upperSum != upper || lowerSum != lower) {
            return new ArrayList<>();
        }
        
        return res;
    }
}