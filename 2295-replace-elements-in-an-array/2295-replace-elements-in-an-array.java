class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }

        for (int i = 0; i < m; i++) {
            int old = operations[i][0];
            int newNum = operations[i][1];

            nums[map.get(old)] = newNum;
            map.put(newNum, map.get(old));
            map.remove(old);
        }

        return nums;
    }
}