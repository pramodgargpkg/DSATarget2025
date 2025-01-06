package leetcode;

import java.util.Arrays;

public class Problem_169_MajorityElements {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        return nums[nums.length / 2];
    }

    public int mooreVoting(int[] nums) {
        int candidate = nums[0], votes = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == candidate) {
                votes++;
            } else {
                votes--;
            }
            if (votes == 0) {
                candidate = nums[i];
                votes = 1;
            }
        }
        return candidate;
    }
}
