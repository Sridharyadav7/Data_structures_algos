class Solution {
    public String resultingString(String s) {
        int len = s.length();
        if (len < 2) {
            return s;
        } 
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < len; i++) {
            if (!stack.empty()) {
                int val1 = (int) stack.peek() - 97;
                int val2 = (int) s.charAt(i) - 97;

                if ((val1 == (val2 + 1) % 26) || (val2 == (val1 + 1) % 26)) {
                    stack.pop();
                }
                else {
                    stack.add(s.charAt(i));
                }
            }
            else {
                stack.add(s.charAt(i));
            }
        }

        StringBuilder res = new StringBuilder();
        while (!stack.empty()) {
            res.append(stack.pop());
        }

        return res.reverse().toString();
    }
}