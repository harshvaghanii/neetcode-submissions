class Solution {
    public int leastInterval(char[] tasks, int k) {
        Queue<Pair> q = new LinkedList<>();
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        Map<Character, Integer> map = new HashMap<>();
        int res = 0;

        // Update the map with frequencies

        for (char c : tasks) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (char c : map.keySet()) {
            maxHeap.offer(map.get(c));
        }

        while (!maxHeap.isEmpty() || !q.isEmpty()) {

            if (!q.isEmpty() && q.peek().time == res) {
                maxHeap.offer(q.poll().element);
            }

            if (!maxHeap.isEmpty()) {
                int freq = maxHeap.poll();
                freq -= 1;
                if (freq > 0)
                    q.offer(new Pair(freq, res + k + 1));
            }
            res += 1;
        }

        return res;

    }
}

class Pair {
    int element;
    int time;

    public Pair(int element, int time) {
        this.element = element;
        this.time = time;
    }
}