package leetcode;

public class Problem_238_ProductOfArrayExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        result[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            result[i] = nums[i] * result[i + 1];
        }

        for (int i = 1; i < n; i++) {
            nums[i] = nums[i - 1] * nums[i];
        }

        result[0] = result[1];
        for (int i = 1; i < n - 1; i++) {
            result[i] = result[i + 1] * nums[i - 1];
        }
        result[n - 1] = nums[n - 1];
        return result;
    }
}
