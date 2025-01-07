package leetcode;

public class Problem_151_ReverseWordsInString {
    public String reverseWords(String s) {
        String[] words = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            words[i] = words[i].trim();
            if (!words[i].isEmpty()) {
                sb.append(words[i]).append(" ");
            }

        }
        return sb.toString().trim();
    }
}
