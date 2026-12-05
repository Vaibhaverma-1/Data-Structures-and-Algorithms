class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        int n = s.length();
        for (int i = 0; i < n; i++) {
            char curr = s.charAt(i);
            if (!stack.isEmpty() && isConsecutive(stack.peek(), curr)) {
                stack.pop();
            } else {
                stack.push(curr);
            }
        }

        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }
        return sb.reverse().toString();
    }

    private boolean isConsecutive(char a, char b) {
       
        return Math.abs(a - b) == 1 || (a == 'z' && b == 'a') || (a == 'a' && b == 'z');
    }
}
