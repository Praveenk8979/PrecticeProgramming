package LRU;

import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class LRUCacheThird {
    //using Map & Deque
    private final int capacity;
    private Map<Integer, Integer> map;
    private Deque<Integer> deque; // maintains order: front = most recent

    public LRUCacheThird(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.deque = new LinkedList<>();
    }

    public int get(int key) {
        if (!map.containsKey(key)) return -1;

        // Move key to front (most recently used)
        deque.remove(key);
        deque.addFirst(key);
        return map.get(key);
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            deque.remove(key); // remove old position
        } else if (deque.size() == capacity) {
            int lru = deque.removeLast(); // least recently used
            map.remove(lru);
        }

        deque.addFirst(key); // add to front
        map.put(key, value);
    }

    public void printCache() {
        System.out.print("Cache: ");
        for (int key : deque) {
            System.out.print("[" + key + "=" + map.get(key) + "] ");
        }
        System.out.println();
    }
}
