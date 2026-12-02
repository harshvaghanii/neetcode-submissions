class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;

        PriorityQueue<ListNode> minHeap = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (ListNode node : lists) {
            if (node != null)
                minHeap.offer(node);
        }

        while (!minHeap.isEmpty()) {
            ListNode node = minHeap.poll();
            temp.next = new ListNode(node.val);
            temp = temp.next;
            if (node.next != null)
                minHeap.offer(node.next);
        }

        return dummy.next;

    }
}