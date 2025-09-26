//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.Collections;
//import java.util.Comparator;
//import java.lang.Double;
//import java.util.function.ToDoubleFunction;
//
//public class FractionalKnapsack {
//    public int solve(ArrayList<Integer> A, ArrayList<Integer> B, int C) {
//        ArrayList<Pair> list = new ArrayList<>();
//
//
//
//        for(int i=0; i<A.size(); i++){
//            list.add(new Pair(A.get(i), B.get(i)));
//        }
//
//        Collections.sort(list,Collections.reverseOrder());
//
//        double ans=0;
//
//        for(int i=0; i<list.size(); i++){
//            if(list.get(i).weight <= C){
//                ans += list.get(i).val;
//                C -= list.get(i).weight;
//            }else{
//                ans = ans + ((double)list.get(i).val/(double)list.get(i).weight)*C;
//                break;
//            }
//        }
//
//        return (int)Math.floor(ans*10*10);
//    }
//}
//class Pair {
//    int val;
//    int weight;
//
//    Pair(int v, int w){
//        this.val = v;
//        this.weight = w;
//    }
//
////    @Override
////    public int compareTo(Pair o) {
////        return Comparator.comparingDouble((double)(this.val/this.weight)-(double)(o.val/o.weight));
////    }
////
////    @Override
////    public Comparator<Pair> thenComparingDouble(ToDoubleFunction<? super Pair> keyExtractor) {
////        return Comparator.super.thenComparingDouble(keyExtractor);
////    }
//
//
////    @Override
////    public int compareTo(Pair o){
////        return (double)(this.val/this.weight)-(double)(o.val/o.weight);
////    }
//}
