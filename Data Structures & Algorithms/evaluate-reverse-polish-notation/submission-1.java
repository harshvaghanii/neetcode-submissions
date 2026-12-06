class Solution {
    public int evalRPN(String[] tokens) {
        Stack<String> stack = new Stack<>();

        for (String c : tokens) {
            if (!isOperator(c)) {
                stack.push(c);
                continue;
            }
            int b = Integer.parseInt(stack.pop());
            int a = Integer.parseInt(stack.pop());
            int res = operation(a, b, c);
            stack.push(String.valueOf(res));
        }
        return Integer.parseInt(stack.pop());
    }

    private boolean isOperator(String c) {
        return c.equals("*") || c.equals("+") || c.equals("-") || c.equals("/");
    }

    private int operation(int a, int b, String c) {
        if (c.equals("+")) {
            return a + b;
        } else if (c.equals("-")) {
            return a - b;
        } else if (c.equals("*")) {
            return a * b;
        } else {
            return a / b;
        }
    }
}
