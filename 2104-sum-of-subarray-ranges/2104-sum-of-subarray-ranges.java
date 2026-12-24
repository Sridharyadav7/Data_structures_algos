class Solution {
    public long subArrayRanges(int[] nums) {
        int len = nums.length;
        long maximums = 0;
        long minimums = 0;
        int pse[] = pse(len, nums);
        int nse[] = nse(len, nums);
        int pge[] = pge(len, nums);
        int nge[] = nge(len, nums);

        for (int i = 0; i < len; i++) {
            long curr = (long) (i - pse[i]) * (nse[i] -  i);
            curr = nums[i] * curr;
            minimums += curr;

            curr = (long) (i - pge[i]) * (nge[i] - i);
            curr = nums[i] * curr;
            maximums += curr;
        }

        return maximums - minimums;
    }

    public int[] pse(int n, int nums[]) {
        Stack<Integer> stack = new Stack<>();
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                arr[i] = -1;
            }
            else {
                arr[i] = stack.peek();
            }
            stack.push(i);
        }

        return arr;
    }
    public int[] nse(int n, int nums[]) {
        Stack<Integer> stack = new Stack<>();
        int arr[] = new int[n];

        for (int i = n-1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] > nums[i]) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                arr[i] = n;
            }
            else {
                arr[i] = stack.peek();
            }
            stack.push(i);
        }

        return arr;
    }
    public int[] pge(int n, int nums[]) {
        Stack<Integer> stack = new Stack<>();
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] <= nums[i]) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                arr[i] = -1;
            }
            else {
                arr[i] = stack.peek();
            }
            stack.push(i);
        }

        return arr;
    }
    public int[] nge(int n, int nums[]) {
        Stack<Integer> stack = new Stack<>();
        int arr[] = new int[n];

        for (int i = n-1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                arr[i] = n;
            }
            else {
                arr[i] = stack.peek();
            }
            stack.push(i);
        }

        return arr;
    }
}
