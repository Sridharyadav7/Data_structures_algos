class Solution {
    public long minOperationsToMakeMedianK(int[] nums, int k) {
        int len = nums.length;
        Arrays.sort(nums);

        int ind = len / 2;
        long res = 0;

        if (k < nums[ind]) {
            while (ind >= 0 && nums[ind] > k) {
                res += nums[ind] - k;
                ind--;
            }
        }
        else if (k > nums[ind]) {
            while (ind < len && k > nums[ind]) {
                res += k - nums[ind];
                ind++;
            }
        }

        return res;
    }
}