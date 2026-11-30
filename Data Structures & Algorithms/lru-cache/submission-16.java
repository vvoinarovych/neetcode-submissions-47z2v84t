class LRUCache {
    Map<Integer, Node> map;
    Node head = new Node(-1,-1);
    Node tail = new Node(-1,-1);
    int cap;
    public LRUCache(int capacity) {
        map = new HashMap<>();
        head.next = tail;
        tail.prev = head;
        cap = capacity;
    }
    
    public int get(int key) {
        if(map.containsKey(key)){
            Node result = map.get(key);
            this.remove(result);
            this.insertToHead(result);
            return result.val;
        }
        return -1; 
    }

    private void remove(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
    //1 - 2
    //1>   <2>    <3
    private void insertToHead(Node node){
        node.next = head.next;
        head.next.prev = node;
        node.prev = head;
        head.next = node;
    }
    
    public void put(int key, int value) {
        Node node;
        if(map.containsKey(key)){
            node = map.get(key);
            this.remove(node);
            node.val = value;            
        }else{
            node = new Node(key, value);
            map.put(key, node);
        }
        this.insertToHead(node);
        if(map.size() > cap){
            Node toRemove = tail.prev;
            map.remove(toRemove.key);
            this.remove(toRemove);
        }

    }

    class Node{
        Node prev;
        Node next;
        int key;
        int val;

        public Node(int key, int val){
            this.key = key;
            this.val = val;
        }
    }
}
