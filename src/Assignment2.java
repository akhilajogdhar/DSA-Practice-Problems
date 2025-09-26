import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Assignment2 {

    public static int getSmallerSubArr(ArrayList<Integer> A) {
        HashMap<Integer, FrePair> map = new HashMap<>();
        ArrayList<Integer> ans = new ArrayList<>();
        int maxFrequency = Integer.MIN_VALUE;

        for (int i = 0; i < A.size(); i++) {
            if(map.containsKey(A.get(i))){
                FrePair p = map.get(A.get(i));
                p.frequency++;
                p.laIndex = i;
                maxFrequency = Math.max(p.frequency, maxFrequency);
            }else{
                map.put(A.get(i), new FrePair(1, i, i));
            }
        }
        int st=Integer.MAX_VALUE, end=Integer.MIN_VALUE;

        for(Map.Entry<Integer, FrePair> m: map.entrySet()){
            if(m.getValue().frequency == maxFrequency){
                st = Math.min(st, m.getValue().stIndex);
                end = Math.max(end, m.getValue().laIndex);
            }
        }

        for(int i=st; i<= end; i++){
            System.out.println(A.get(i));
        }

        return end-st+1;

    }
//            if(map.containsKey(A.get(i))){
//                FrePair p = map.get(A.get(i));
//                p.frequency++;
//                p.laIndex = i;
//            }else{
//                map.put(A.get(i), new FrePair(1, i, i));
//            }

//    public int getSmallerSubArrLen(ArrayList<Integer> A){
//        HashMap<Integer, Integer> map = new HashMap<>();
//        ArrayList<Integer> ans = new ArrayList<>();
//        int maxFrequency = Integer.MIN_VALUE;
//
//        for(int i=0; i<A.size(); i++){
//            map.put(A.get(i), map.getOrDefault(A.get(i), 0)+1);
//            maxFrequency = Math.max(maxFrequency, map.get(A.get(i)));
//        }
//
//        for(Map.Entry<Integer, Integer> m: map.entrySet()){
//            if(m.getValue()==maxFrequency){
//
//            }
//        }
//
//    }


    public static void main(String[] args) {
        ArrayList<Integer> A = new ArrayList<>();


        A.add(1);
        A.add(2);
        A.add(2);
        A.add(3);
        A.add(3);
       // A.add(5);
       // A.add(6);
//        A.add(6);
//        A.add(3);
//        A.add(3);
//        A.add(6);
//        A.add(7);
//        A.add(8);
//        A.add(7);
//        A.add(3);
//        A.add(7);

        int ans = getSmallerSubArr(A);
        System.out.println(ans);
    }
}
