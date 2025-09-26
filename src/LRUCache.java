import java.security.Key;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.*;

public class LRUCache {

    class DLNode{
        int data;
        int value;
        DLNode prev;
        DLNode next;

        public DLNode(int data, int value, DLNode prev, DLNode next) {
            this.data = data;
            this.value = value;
            this.prev = null;
            this.next = null;
        }
        public DLNode(int data, int value){
            this.data = data;
            this.value = value;
        }
        public DLNode(){

        }
    }
    private final int CACHE_SIZE;

    private Map<Integer, DLNode> map;
    private DLNode head, tail;

    public LRUCache(int capacity) {
        this.CACHE_SIZE = capacity;
        this.map = new HashMap<>();
        this.head = new DLNode();
        this.tail = new DLNode();
        head.next = tail;
        tail.prev = head;
    }
    public int get(int key) {
        if(map.containsKey(key)){
            DLNode node = map.get(key);
            remove(node);
            addFirst(node);
            return node.value;
        }else
            return -1;
    }

    public void remove(DLNode node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public void addFirst(DLNode node){
        DLNode prevEnd = tail.prev;
        prevEnd.next = node;
        node.prev = prevEnd;
        node.next = tail;
        tail.prev = node;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            DLNode node = map.get(key);
            remove(node);
        }
        DLNode node = new DLNode(key, value);
        map.put(key, node);
        addFirst(node);
        if (map.size() > CACHE_SIZE) {
            DLNode nodeToDelete = head.next;
            remove(nodeToDelete);
            map.remove(map.get(key));
        }
    }
}
