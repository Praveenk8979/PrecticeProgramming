package LRU;

import java.util.HashMap;

public class LRUCache {
    //using HashMap & Doubly linked list
    class Node {
        int key, value;
        Node prev, next;

        public Node(int k, int v) {
            key = k;
            value = v;
        }
    }

    private final int capacity;
    private HashMap<Integer, Node> map;
    private Node head, tail; // dummy head & tail

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();

        // Initialize dummy head and tail
        head = new Node(0, 0);
        tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if (!map.containsKey(key)) return -1;

        // Move node to front
        Node node = map.get(key);
        remove(node);
        insertToFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            // Remove old node
            remove(map.get(key));
        }

        if (map.size() == capacity) {
            // Remove least recently used from end
            remove(tail.prev);
        }

        Node newNode = new Node(key, value);
        insertToFront(newNode);
    }

    private void remove(Node node) {
        map.remove(node.key);
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insertToFront(Node node) {
        map.put(node.key, node);
        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }

    // For debugging: display current state
    public void printCache() {
        Node curr = head.next;
        System.out.print("Cache: ");
        while (curr != tail) {
            System.out.print("[" + curr.key + "=" + curr.value + "] ");
            curr = curr.next;
        }
        System.out.println();
    }
}
