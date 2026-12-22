/*
Problem: 20. Valid Parentheses
Source: LeetCode https://leetcode.com/problems/valid-parentheses/
Difficulty: Easy | Status: Accepted (103/103 test cases, 22 Dec 2026)
Approach: Stack. Push every opening bracket. For a closing bracket, the top
          of the stack must be its matching opening bracket, otherwise the
          string is invalid. A valid string ends with an empty stack.
Complexity: Time O(n), Space O(n)
*/
import java.util.Stack;

class ValidParentheses {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((ch == ')' && top != '(') ||
                    (ch == ']' && top != '[') ||
                    (ch == '}' && top != '{')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        ValidParentheses v = new ValidParentheses();
        System.out.println(v.isValid("()[]{}")); // true
        System.out.println(v.isValid("(]"));     // false
    }
}
