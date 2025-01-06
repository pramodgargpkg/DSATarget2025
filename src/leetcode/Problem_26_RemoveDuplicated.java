package leetcode;

public class Problem_26_RemoveDuplicated {
    public int removeDuplicates(int[] nums) {
        int first_pointer = 0, second_pointer = 1;
        while (second_pointer < nums.length) {
            if (nums[second_pointer] == nums[first_pointer]) {
                second_pointer++;
            } else {
                first_pointer++;
                nums[first_pointer] = nums[second_pointer];
                second_pointer++;
            }
        }
        return first_pointer + 1;
    }
}
