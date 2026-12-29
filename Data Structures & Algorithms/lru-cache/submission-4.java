class LRUCache {
    private static class Node{
        int key, val;
        Node prev, next;
        //constructor
        public Node(int key, int val){
            this.key = key;
            this.val = val;
        }
    }

    Map<Integer, Node> lruMap;

    private final int capacity;
    Node head;
    Node tail;

    public LRUCache(int capacity) {
        lruMap = new HashMap<>();
        head = new Node(0, 0);
        tail = new Node(0, 0);
        this.capacity = capacity;

        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(lruMap.containsKey(key)){
            Node cur = lruMap.get(key);
            remove(cur);
            insertToHead(cur);
            return cur.val;
        }else{
            return -1;
        }
    }
    
    public void put(int key, int value) {
        if(lruMap.containsKey(key)){
            Node cur = lruMap.get(key);
            remove(cur);
            insertToHead(cur);
            cur.val = value;
        }else{
            Node newNode = new Node(key, value);
            lruMap.put(key, newNode);
            insertToHead(newNode);
        }

        if(lruMap.size() > capacity){
            Node removed = tail.prev;
            remove(removed);
            lruMap.remove(removed.key);
        }
    }

    private void remove(Node cur){
        cur.prev.next = cur.next;
        cur.next.prev = cur.prev;
    }

    private void insertToHead(Node cur){
        cur.next = head.next;
        cur.next.prev = cur;
        head.next = cur;
        cur.prev = head;
    }
}
