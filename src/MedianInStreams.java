import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class MedianInStreams {

    public ArrayList<Integer> solve(ArrayList<Integer> A) {

        ArrayList<Integer> ans = new ArrayList<>();
        //Max heap
        PriorityQueue<Integer> leftArr = new PriorityQueue<>(Collections.reverseOrder());

        //Min heap
        PriorityQueue<Integer> rightArr = new PriorityQueue<>();

        leftArr.add(A.get(0));

        for(int i=1; i<A.size(); i++){
            if(A.get(i)>leftArr.peek()){
                rightArr.add(A.get(i));
            }else{
                leftArr.add(A.get(i));
            }

            int diff = Math.abs(leftArr.size()-rightArr.size());
            if(diff >1){
                balance(leftArr, rightArr);
            }

            if(leftArr.size()>rightArr.size()){
                ans.add(leftArr.peek());
            }else if(rightArr.size() > leftArr.size()){
                ans.add(rightArr.peek());
            }else{
                ans.add((leftArr.peek() + rightArr.peek())/2);
            }
        }
        return ans;
    }

    public void balance(PriorityQueue<Integer> l, PriorityQueue<Integer> r){
        if(l.size() > r.size()){
            r.add(l.poll());
        }else{
            l.add(r.poll());
        }
    }

    public int solve12(ArrayList<Integer> A, int B) {
        int[] S = {9,818,174,237,892,109,522,27,59,336,605,865,714,86,708,535,138,948,836,287,179,754,466,856,153,53,958,951,262,341,769,491,772,509,336,120,98,805,169,984,520,447,256,266,348,351,60,563,45,638,29,479,400};
        Arrays.sort(S);

        for(int i=0; i< S.length; i++){
            System.out.println(S[i]);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int i=0; i<A.size(); i++){
            pq.add(A.get(i));
        }

        int eaten=0;

        while(pq.size()>0){
            int min1 = pq.poll();
            if(min1 > B){
                break;
            }else if(min1 <= B){
                int ele =  (int)Math.floor(min1/2);
                eaten += ele;
                int remainingCandies = (min1-ele);
                int min2 = pq.poll();
                pq.add(remainingCandies+min2);
            }

            // pq.add(Math.floor(ele/2)+min2);
        }

        return eaten;
    }

    public static void main(String[] args) {
        MedianInStreams md = new MedianInStreams();
        ArrayList<Integer> A = new ArrayList<>();
        A.add(1);
        md.solve12(A,2);
    }
}
