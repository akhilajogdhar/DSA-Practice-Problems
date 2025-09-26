import java.util.ArrayList;
import java.util.PriorityQueue;

public class KthLargestInArr {
    public ArrayList<Integer> solve(int A, ArrayList<Integer> B) {

        ArrayList<Integer> ans = new ArrayList<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        int i=0;
        for(i=0; i<A-1; i++){
            ans.add(-1);
            pq.add(B.get(i));
        }

        pq.add(B.get(i));

        System.out.println(pq.peek());
        for(int j=A; j<B.size(); j++){
            if(B.get(j) > pq.peek()){
                //System.out.println(pq.poll());
                ans.add(pq.poll());
                pq.add(B.get(j));
            }else{
                ans.add(pq.poll());
            }
        }


        return ans;
    }

    public static void main(String[] args) {
        KthLargestInArr kl = new KthLargestInArr();
        ArrayList<Integer> B = new ArrayList<>();
        B.add(15);
        B.add(20);
        B.add(99);
        B.add(-1);
        kl.solve(2,B);
    }
}
