// Reconstructed from practice notes. Run with assertions enabled (java -ea).
import java.util.ArrayDeque;
import java.util.Deque;

// https://leetcode.com/problems/valid-parentheses/
// Store the expected closing brackets. O(n) time and O(n) space.
public class ValidParentheses {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '(' -> stack.push(')');
                case '[' -> stack.push(']');
                case '{' -> stack.push('}');
                default -> {
                    if (stack.isEmpty() || stack.pop() != c) return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        var solver = new ValidParentheses();
        assert solver.isValid("{[()]}");
        assert !solver.isValid("([)]");
        assert !solver.isValid("]");
        assert !solver.isValid("(");
    }
}
