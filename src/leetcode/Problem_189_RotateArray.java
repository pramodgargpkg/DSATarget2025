package leetcode;

public class Problem_189_RotateArray {
    public void rotate(int[] nums, int k) {

        int n = nums.length;
        k = k % n;
        if (k == 0) {
            return;
        }

//        1. Reverse first n-k
        reverse(nums, n - k, n - 1);

//        2. swap
        int i = 0, j = n - 1;
        while (j > i) {
            int temp = nums[j];
            nums[j] = nums[i];
            nums[i] = temp;
            i++;
            j--;
        }

//        3. reverse last k
        reverse(nums, k, n - 1);
    }

    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

    //    solution2
    public void rotate2(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        if (k == 0) {
            return;
        }
        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

}
