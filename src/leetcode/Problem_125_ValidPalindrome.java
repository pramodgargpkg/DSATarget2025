package leetcode;

public class Problem_125_ValidPalindrome {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        s = s.replaceAll("[^A-Za-z0-9]", "");
        return s.contentEquals(new StringBuilder(s).reverse());
    }
}
