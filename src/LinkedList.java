import java.awt.*;
import java.util.PriorityQueue;

public class LinkedList {
    Node head;

    static class Node{
        Node next;
        int data;

        Node(int d){
            data = d;
        }
    }

    //A->B->C->D
//
//    public Node reverse(Node head){
//        Node temp = head;
//
//        while(){
//
//        }
//    }

    public static LinkedList insert(int data, LinkedList list){
        Node new_node = new Node(data);
        new_node.next = null;
        if(list.head == null) {
            list.head = new_node;
        }else{
            Node last = list.head;
            while(last.next != null){
                last = last.next;
            }
            last.next = new_node;
        }
        return list;
    }

    //PriorityQueue<Integer> pq = new PriorityQueue<>();

    public static LinkedList deleteAtPosition(LinkedList list, int index){
        Node curr, prev;
        prev = null;
        curr = list.head;


        //Key at index 0
        if(index == 0 && curr != null){
            list.head = curr.next ;
            return list;
        }

        //Key at differnt index
        int counter = 0;
        while(curr != null ){
            if(counter != index){
                counter++;
                prev = curr;
                curr= curr.next;
            }else{
                prev.next = curr.next;
                break;
            }
        }

        if(curr == null){
            System.out.println("Not found");
            return list;
        }

        return list;
    }

    public static LinkedList deleteByKey(LinkedList list, int key){
        Node curr, prev;
        prev = null;
        curr = list.head;
        if(curr == null)
            return list;

        if(curr.data == key && curr != null) {
            list.head = curr.next;
            return list;
        }

        while(curr.data != key && curr != null){
            prev = curr;
            curr = curr.next;
        }

        if(curr != null)
            prev.next = curr.next;
        else
            System.out.println("not found");

    return list;
    }

    public ListNode getIntersectionNode(ListNode A, ListNode B) {

        ListNode temp1=A;
        ListNode temp2=B;

        int count1=0, count2=0;
        while(temp1 != null){
            count1++;
            temp1 = temp1.next;
        }

        // && temp2.next != null
        while(temp2 != null){
            count2++;
            temp2 = temp2.next;
        }

        ListNode ptr1 = A;
        ListNode ptr2 = B;


        for(int i=0; i <Math.abs(count1 - count2); i++){
            if(count1 > count2){
                ptr1 = ptr1.next;
            }else{
                ptr2 = ptr2.next;
            }
        }

        while(ptr1.val != ptr2.val){
            ptr1 = ptr1.next;
            ptr2 = ptr2.next;
        }

        return ptr1;

    }

    public RandomListNode copyRandomList(RandomListNode head) {

        RandomListNode A = head;

        RandomListNode temp1 = head;

        //1. Insert cloned node after each node
        while(A != null && A.next != null){
            System.out.println(A.label +":");
            RandomListNode clone = A;
            System.out.println(clone.label +":");
            clone.next = A.next;
            A.next = clone;
            if(clone.next != null){
                A = clone.next;
                System.out.println("after clone:"+clone.next.label+ ":");
            }else{
                clone.next = null;
            }


        }

        RandomListNode B = head;
        while(B != null){
            System.out.println(B.label);
        }



        //Update random pointers

        while(temp1 != null){
            if(temp1.random != null){
                temp1.next.random = temp1.random.next;
            }
            temp1 = temp1.next.next;
        }


        //Extract copied LL

        RandomListNode original = head;
        RandomListNode copy = head.next;
        RandomListNode temp = copy;

        while(original != null && copy != null){

            if(original.next != null){
                original.next.next = original.next;
            }

            if(copy.next != null){
                copy.next.next = copy.next;
            }

            original = original.next;
            copy = copy.next;
        }

        return temp;
        // RandomListNode temp2 = head.next;
        // RandomListNode ans = head.next;
        // head = head.next;
        // while(temp2 != null){
        //     temp2.next = temp2.next.next;
        // }

        //return head;

    }
}
