import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;

public class FlipKartGreedy {
    public int solve(ArrayList<Integer> A, ArrayList<Integer> B) {
        // Comparator<Pair> comparator = new Comparator<>(){

        //     @Override
        //     public int compare(int x, int y){

        //     }
        // };

        ArrayList<Pair2> arr = new ArrayList<>();
        //Pair[] pair = new Pair[A.length];
        for(int i=0; i<A.size(); i++){
            arr.add(new Pair2(A.get(i), B.get(i)));
        }

        Collections.sort(arr, new Comparator<Pair2>(){

            @Override
            public int compare(Pair2 p1, Pair2 p2){
                return p1.expiryTime-p2.expiryTime;
            }
        });

        for(int i=0; i<arr.size(); i++){
            System.out.println(arr.get(i).expiryTime);
        }
        //743645718

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        int T=0;
        for(int i=0; i<A.size(); i++){
            if(A.get(i) > T){
                pq.add(B.get(i));
                T++;
            }else{
                if(pq.peek() < B.get(i)){
                    pq.poll();
                    pq.add(B.get(i));
                }
            }
        }

        long ans=0;
        int mod = 1000000007;

        while(pq.size()>0){
            ans += pq.poll();
        }

        return (int) ans%mod;
    }
}
