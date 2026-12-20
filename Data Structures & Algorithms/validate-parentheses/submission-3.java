class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(')');
            } else if (c == '{') {
                stack.push('}');
            } else if (c == '[') {
                stack.push(']');
            } else {
                try {
                    if (stack.pop() != c) return false;
                } catch (NoSuchElementException e) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}
