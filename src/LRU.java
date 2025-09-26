import java.util.HashMap;
import java.util.Map;


public class LRU {
    int capacity;
    int size;
    Node1 head;
    Node1 tail;
    Map<Integer, Node1> map;

    public LRU(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.head = new Node1(-1,-1);
        this.tail = new Node1(-1, -1);
        head.next = tail;
        tail.prev = head;
        this.map = new HashMap<>();
    }

    public void addToTail(Node1 node){

        Node1 currLastNode = tail.prev;
        currLastNode.next = node;
        node.next = tail;
        tail.prev = node;
        node.prev = currLastNode;
    }

    public void remove(Node1 node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public void set(int key, int value) {
        if(map.containsKey(key)){

            Node1 temp = map.get(key);
            remove(temp);

            Node1 nn = new Node1(key, value);
            addToTail(nn);
            map.put(key, nn);

        }else{ //does not contain key

            if(map.size()<capacity){

                Node1 nn = new Node1(key, value);
                addToTail(nn);
                map.put(key, nn);
                size++;

            }else if(map.size() == capacity){
                //remove from head
                int k = head.next.key;
                remove(head.next);
                map.remove(k);

                //add to tail
                Node1 nn = new Node1(key, value);
                addToTail(nn);
                map.put(key, nn);
            }
        }

    }

    public int get(int key){
        if(map.containsKey(key)){
            Node1 temp = map.get(key);
            int value = temp.value;
            remove(temp);
            addToTail(temp);
            return value;
        }
        else{
            return -1;
        }
    }
}
