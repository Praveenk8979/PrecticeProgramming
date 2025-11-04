package LRU;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCacheSecond extends LinkedHashMap<Integer,Integer> {
    //using LinkedHashMap
    private final int capacity;

    public LRUCacheSecond(int capacity) {
        super(capacity, 0.75f, true); // true = access-order
        this.capacity = capacity;
    }



    public int get(int key) {
        return super.getOrDefault(key, -1);
    }

    public void put(int key, int value) {
        super.put(key, value);
    }

    // Automatically called after each put
    @Override
    protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
        return size() > capacity; // remove if size exceeds capacity
    }
}
