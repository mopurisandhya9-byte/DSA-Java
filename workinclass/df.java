import java.util.*;

class df {
    public static void main(String[] args) {

        String str = "abcabcbb";

        HashSet<Character> set = new HashSet<>();

        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < str.length(); right++) {

            while (set.contains(str.charAt(right))) {
                set.remove(str.charAt(left));
                left++;
            }

            set.add(str.charAt(right));

            int len = right - left + 1;

            maxLen = Math.max(maxLen, len);
        }

        System.out.println(maxLen);
    }
}