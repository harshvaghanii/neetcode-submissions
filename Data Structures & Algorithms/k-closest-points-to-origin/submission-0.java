class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Point> maxHeap = new PriorityQueue<Point>((x, y) -> (int) (y.getDistanceFromOrigin(y.x, y.y) -
                x.getDistanceFromOrigin(x.x, x.y)));
        int[][] res = new int[k][2];
        for (int i = 0; i < points.length; i++) {
            int x = points[i][0];
            int y = points[i][1];
            Point point = new Point(x, y);
            if (maxHeap.size() < k) {
                maxHeap.offer(point);
            } else {
                if (point.getDistanceFromOrigin(x, y) < maxHeap.peek().getDistanceFromOrigin(maxHeap.peek().x,
                        maxHeap.peek().y)) {
                    maxHeap.poll();
                    maxHeap.offer(point);
                }
            }
        }
        int index = 0;
        while (!maxHeap.isEmpty()) {
            Point point = maxHeap.poll();
            res[index][0] = point.x;
            res[index][1] = point.y;
            index += 1;
        }
        return res;
    }
}

class Point {
    int x;
    int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public double getDistanceFromOrigin(int x, int y) {
        return (x * (double) x) + (y * (double) y);
    }
}