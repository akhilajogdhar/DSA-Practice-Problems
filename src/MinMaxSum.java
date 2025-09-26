//import java.util.*;
//import java.util.LinkedList;
//
//public class MinMaxSum {
//
//    public static void main(String[] args) {
//        MinMaxSum mn = new MinMaxSum();
//        List<Integer> A = new ArrayList<>();
//        A = Arrays.asList(2,5,-1,7,-3,-1,-2);
//        mn.solve(A, 4);
//    }
//    int mod = 1000000007;
//    public int solve(List<Integer> A, int B) {
//        long sum=0;
//
//        //long minSum = 0;
//        long maxSum = slidingMaximum(A, B);
//        long minSum = slidingMinimum(A, B);
//        System.out.println("maxSum:"+maxSum);
//        System.out.println("minSum:"+minSum);
//
//        sum = (maxSum+minSum)%mod;
//
//        return (int)sum;
//    }
//
//    public long slidingMaximum(final List<Integer> A, int B) {
//        long maxSum=0;
//
////        Queue<Integer> q = new ArrayDeque<>();
////        q.offer()
//        Deque<Integer> dq = new LinkedList<>();
//        //Deque<Integer> dq = new LinkedList<Integer>();
//        for(int i=0; i<B; i++){
//            //remove smaller elements
//            while(dq.size() > 0 && A.get(dq.getLast()) < A.get(i)){
//                dq.removeLast();
//            }
//            //insert current index
//            dq.addLast(i);
//        }
//
//        maxSum = A.get(dq.getFirst());
//
//        for(int i=B; i<A.size(); i++){
//            //remove smaller elements
//            while(dq.size() > 0 && A.get(dq.getLast()) < A.get(i)){
//                dq.removeLast();
//            }
//
//            //insert current index
//            dq.addLast(i);
//
//            //Update the ans
//            if(dq.getFirst() <= i-B){
//                dq.removeFirst();
//            }
//
//            maxSum = maxSum + A.get(dq.getFirst());
//        }
//
//        return maxSum;
//    }
//
//    public long slidingMinimum(final ArrayList<Integer> A, int B) {
//        long minSum=0;
//
//        Deque<Integer> dq = new LinkedList<>();
//        for(int i=0; i<B; i++){
//            //remove smaller elements
//            while(dq.size() > 0 && A.get(dq.getLast()) > A.get(i)){
//                dq.removeLast();
//            }
//            //insert current index
//            dq.addLast(i);
//        }
//
//        minSum = (long)A.get(dq.getFirst());
//
//        for(int i=B; i<A.size(); i++){
//            //remove smaller elements
//            while(dq.size() > 0 && A.get(dq.getLast()) > A.get(i)){
//                dq.removeLast();
//            }
//
//            //insert current index
//            dq.addLast(i);
//
//            //Update the ans
//            if(dq.getFirst() <= i-B){
//                dq.removeFirst();
//            }
//
//            //System.out.println(A.get(dq.getFirst()));
//            minSum =(minSum + (long)A.get(dq.getFirst()));
//            // System.out.println(minSum);
//        }
//
//        return minSum;
//    }
//}
