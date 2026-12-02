class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Stack<Double> stack = new Stack<>();
        int n = position.length;
        Pair[] arr = new Pair[n];
        for (int i = 0; i < n; i++) {
            int p = position[i];
            int s = speed[i];
            Pair pair = new Pair(p, s);
            arr[i] = pair;
        }
        Arrays.sort(arr, (a, b) -> b.position - a.position);

        for (int i = 0; i < n; i++) {
            Pair p = arr[i];
            double targetTimeForCurrentCar = getTime(p.position, p.speed, target);
            if (stack.isEmpty() || targetTimeForCurrentCar > stack.peek())
                stack.push(targetTimeForCurrentCar);
        }
        return stack.size();
    }

    public double getTime(int position, int speed, int target) {
        return (target - position) / (double) speed;
    }

}

class Pair {
    int position;
    int speed;

    public Pair(int position, int speed) {
        this.position = position;
        this.speed = speed;
    }
}