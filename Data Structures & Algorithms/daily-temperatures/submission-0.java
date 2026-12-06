class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] res = new int[temperatures.length];
        Stack<Integer> stack = new Stack<>();

        for (int index = 0; index < temperatures.length; index++) {
            while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[index]) {
                res[stack.peek()] = index - stack.peek();
                stack.pop();
            }
            stack.push(index);
        }
        return res;
    }
}
