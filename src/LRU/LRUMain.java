package LRU;

public class LRUMain {
    public static void main(String[] args) {


       // LRUCache cache = new LRUCache(3);

//        cache.put(1, 100);
//        cache.put(2, 200);
//        cache.put(3, 300);
//        cache.printCache(); // [3=300] [2=200] [1=100]
//
//        cache.get(2); // Access 2
//        cache.printCache(); // [2=200] [3=300] [1=100]
//
//        cache.put(4, 400); // Evicts key 1
//        cache.printCache(); // [4=400] [2=200] [3=300]
//
//        System.out.println("Get 1: " + cache.get(1)); // -1 (evicted)
//        System.out.println("Get 3: " + cache.get(3)); // 300
//        cache.printCache(); // [3=300] [4=400] [2=200]

//

//        LRUCacheThird cache=new LRUCacheThird(3);
//        cache.put(1, 100);
//        cache.put(2, 200);
//        cache.put(3, 300);
//        cache.printCache(); //[3=300] [2=200] [1=100]
//
//        System.out.println("Get 1: " + cache.get(1)); // 100
//        cache.printCache(); // [1=100] [3=300][2=200]
//
//        cache.put(4, 400); // Evicts 2
//        cache.printCache(); // [4=400] [1=100][3=300]
//
//        System.out.println("Get 2: " + cache.get(2)); // -1

//        LRUCacheFourth cache=new LRUCacheFourth(2);
//        cache.put(1, 100);
//        cache.put(2, 200);
//        cache.printCache(); // [1=100] [2=200]
//
//        cache.get(1);       // Access 1 → move to end
//        cache.printCache(); // [2=200] [1=100]
//
//        cache.put(3, 300);  // Evict 2
//        cache.printCache(); // [1=100] [3=300]
//
//        System.out.println("Get 2: " + cache.get(2)); // -1
//        System.out.println("Get 1: " + cache.get(1)); // 100

//        LRUCacheFifth<Integer> lruStack=new LRUCacheFifth<>();
//        lruStack.push(10);
//        lruStack.push(20);
//        lruStack.push(30);
//        lruStack.printStack(); // [10, 20, 30]
//
//        lruStack.push(20);     // move 20 to top
//        lruStack.printStack(); // [10, 30, 20]
//
//        System.out.println("Pop: " + lruStack.pop()); // 20
//        lruStack.printStack(); // [10, 30]
//
//        System.out.println("Contains 10? " + lruStack.contains(10));
//        System.out.println("Size: " + lruStack.size()); // 2

        LRUCacheSix cache=new LRUCacheSix(3);

        cache.put(1, 100);
        cache.put(2, 200);
        cache.put(3, 300);
        cache.printCache(); // [3=300] [2=200] [1=100]

        cache.get(2);
        cache.printCache(); // [2=200] [3=300] [1=100]

        cache.put(4, 400); // Evicts 1
        cache.printCache(); // [4=400] [2=200] [3=300]

        System.out.println("Get 1: " + cache.get(1)); // -1
        System.out.println("Get 3: " + cache.get(3)); // 300
        cache.printCache(); // [3=300] [4=400] [2=200]
    }
    }

