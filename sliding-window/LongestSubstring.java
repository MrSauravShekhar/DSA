// Reconstructed from practice notes. Run with assertions enabled (java -ea).
import java.util.HashMap;
import java.util.Map;

// https://leetcode.com/problems/longest-substring-without-repeating-characters/
// Expected O(n) time and O(k) space for k distinct characters.
public class LongestSubstring {
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty()) return 0;
        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0, longest = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            Integer previous = lastSeen.put(c, right);
            if (previous != null) left = Math.max(left, previous + 1);
            longest = Math.max(longest, right - left + 1);
        }
        return longest;
    }

    public static void main(String[] args) {
        var solver = new LongestSubstring();
        assert solver.lengthOfLongestSubstring("abba") == 2;
        assert solver.lengthOfLongestSubstring("pwwkew") == 3;
        assert solver.lengthOfLongestSubstring("") == 0;
        assert solver.lengthOfLongestSubstring(null) == 0;
    }
}
