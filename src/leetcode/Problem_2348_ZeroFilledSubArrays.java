package leetcode;

public class Problem_2348_ZeroFilledSubArrays {
    public long zeroFilledSubarray(int[] nums) {
        long total = 0, prev = 0;
        for (int num : nums) {
            if (num == 0) {
                prev = prev + 1;
                total += prev;
            } else {
                prev = 0;
            }
        }
        return total;
    }
}
