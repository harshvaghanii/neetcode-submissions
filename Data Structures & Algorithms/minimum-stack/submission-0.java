class MinStack {
    Stack<Data> stack;

    public MinStack() {
        this.stack = new Stack<>();
    }

    public void push(int val) {
        if (this.stack.isEmpty()) {
            stack.push(new Data(val, val));
        } else {
            int min = Math.min(val, this.stack.peek().minValue);
            stack.push(new Data(val, min));
        }
    }

    public void pop() {
        this.stack.pop();
    }

    public int top() {
        return this.stack.peek().value;
    }

    public int getMin() {
        return this.stack.peek().minValue;
    }
}

class Data {
    int value;
    int minValue;

    public Data(int value, int minValue) {
        this.value = value;
        this.minValue = minValue;
    }
}
