class LRUCache {
    int capacity;
    Map<Integer, Node> map;
    DoublyLinkedList list;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        list = new DoublyLinkedList();
    }

    public int get(int key) {
        if (!map.containsKey(key))
            return -1;
        list.makeHead(map.get(key));
        return map.get(key).value;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            map.get(key).value = value;
            list.makeHead(map.get(key));
        } else {

            Node node = new Node(key, value);
            list.addToHead(node);
            map.put(key, node);

            if (map.size() > capacity) {
                map.remove(list.tail.key);
                list.removeFromTail();
            }

        }
    }
}

class Node {
    int key;
    int value;
    Node next;
    Node prev;

    public Node(int key, int value) {
        this.key = key;
        this.value = value;
    }
}

class DoublyLinkedList {
    Node head;
    Node tail;

    public void addToHead(Node node) {
        if (head == null) {
            head = node;
            tail = node;
            return;
        }
        node.next = head;
        head.prev = node;
        head = node;
    }

    public void removeFromTail() {
        if (tail == null)
            return;
        if (tail == head) {
            head = null;
            tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
    }

    public void makeHead(Node node) {
        if (head == node)
            return;

        node.prev.next = node.next;
        if (node.next != null)
            node.next.prev = node.prev;
        if (node == tail)
            tail = node.prev;
        head.prev = node;
        node.next = head;
        node.prev = null;
        head = node;

    }

}