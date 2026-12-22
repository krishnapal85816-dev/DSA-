
import java.util.*;

class Solution {

    public List<String> letterCombinations(String digits) {

        List<String> ans = new ArrayList<>();

        if (digits.length() == 0) {
            return ans;
        }

        String[] map = {
            "", "", "abc", "def",
            "ghi", "jkl", "mno",
            "pqrs", "tuv", "wxyz"
        };

        backtrack(digits, 0, "", map, ans);

        return ans;
    }

    public void backtrack(String digits, int index,
                          String current, String[] map,
                          List<String> ans) {

        // Base case
        if (index == digits.length()) {
            ans.add(current);
            return;
        }

        // Current digit
        int digit = digits.charAt(index) - '0';

        String letters = map[digit];

        // Try every letter
        for (int i = 0; i < letters.length(); i++) {

            char ch = letters.charAt(i);

            backtrack(digits, index + 1,
                      current + ch, map, ans);
        }
    }
}
