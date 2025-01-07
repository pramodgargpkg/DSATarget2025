package leetcode;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Problem_14_LongestCommonPrefix {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        String first = strs[0], last = strs[strs.length - 1];
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < first.length() && i < last.length() && first.charAt(i) == last.charAt(i)) {
            sb.append(first.charAt(i));
            i++;
        }
        return sb.toString();
    }

}
