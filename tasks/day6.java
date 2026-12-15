// HCL REVIEW ASSESSMENT

import java.util.ArrayList;
import java.util.List;

class Solution {
    // Candies problem
    public List<Boolean> kidsWithCandies(int[] candies, int extra) {
        int maximum = 0;
        for (int candy : candies) {
            maximum = Math.max(maximum, candy);
        }

        List<Boolean> result = new ArrayList<>();
        for (int candy : candies) {
            result.add(candy + extra >= maximum);
        }
        return result;
    }

    // Length of last word
    public int lengthOfLastWord(String s) {
        s = s.trim();
        int length = 0;

        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) != ' ') {
                length++;
            } else if (length > 0) {
                break;
            }
        }

        return length;
    }
}
