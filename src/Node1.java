public class Node1 {
    int key;
    int value;
    static Node1 prev;
    static Node1 next;

    Node1(int key, int value){
        this.key = key;
        this.value = value;
        this.prev = this.next = null;
    }
}
