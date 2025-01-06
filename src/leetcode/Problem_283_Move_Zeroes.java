package leetcode;

public class Problem_283_Move_Zeroes {
    public void moveZeroes(int[] nums) {
        int n = nums.length;
        int zero_pointer = -1, numeric_pointer = 0;
        while (numeric_pointer < n) {
            if (nums[numeric_pointer] != 0) {
                if (zero_pointer != -1) {
//                   perform swap and find next 0;
                    int temp = nums[numeric_pointer];
                    nums[numeric_pointer] = nums[zero_pointer];
                    nums[zero_pointer] = temp;
                    do {
                        zero_pointer++;
                    } while (zero_pointer < numeric_pointer && nums[zero_pointer] != 0);
                }

            } else {
                if (zero_pointer == -1) {
                    zero_pointer = numeric_pointer;
                }

            }

            numeric_pointer++;
        }
    }
}
