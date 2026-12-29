class LRUCache {

    public class Cache{
        int key, val;
        Cache prev, next;
        Cache(int key, int val){
            this.key = key;
            this.val = val;
        }
    }

    private final int capacity;
    Map<Integer, Cache> lruMap;

    Cache head;
    Cache tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        lruMap = new HashMap<>();
        head = new Cache(0, 0);
        tail = new Cache(0, 0);

        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        //has to check if key exists or not
        if(lruMap.containsKey(key)){
            Cache cur = lruMap.get(key);
            //그럼 얘를 linkedlist 현재 위치에서 제거해서 가장 앞으로 옮겨야해
            remove(cur);
            moveToHead(cur);
            return cur.val;
        }else{
            return -1;
        }
    }
    
    public void put(int key, int value) {
        //has to check if key exists or not
        if(lruMap.containsKey(key)){
            //그럼 개를일단 제거 후 
            Cache cur = lruMap.get(key);
            remove(cur);
            moveToHead(cur);
            cur.val = value;
        }else{
            //없다면
            Cache newCache = new Cache(key, value);
            moveToHead(newCache);
            lruMap.put(key, newCache);
        }

        //capacity check if it is over capacity remove the last one in LinkedList
        if(lruMap.size() > capacity){
            Cache removedCache = tail.prev;
            remove(removedCache);
            lruMap.remove(removedCache.key);
        }
    }



    private void remove(Cache cur){
        cur.prev.next = cur.next;
        cur.next.prev = cur.prev;
    }

    private void moveToHead(Cache cur){
        cur.next = head.next;
        cur.next.prev = cur;
        head.next = cur;
        cur.prev = head;
    }
}
