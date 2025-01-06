import leetcode.Problem_189_RotateArray;
import leetcode.Problem_41_FirstMissingPositive;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Problem_41_FirstMissingPositive r = new Problem_41_FirstMissingPositive();
        int[] nums = new int[]{1,2,6,3,5,4};

        System.out.println(r.firstMissingPositive(nums));
    }
}