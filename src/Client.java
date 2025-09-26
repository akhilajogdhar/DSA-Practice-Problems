import java.util.*;
import java.util.stream.Collectors;

public class Client {

    public ArrayList<ArrayList<Integer>> subsetsWithDup(ArrayList<Integer> A) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<ArrayList<Integer>>();

        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for(int i=0; i<A.size(); i++){
            frequencyMap.put(A.get(i), frequencyMap.getOrDefault(A.get(i),0)+1);
        }

        ArrayList<Integer> list = frequencyMap.keySet().stream().collect(Collectors.toCollection(ArrayList::new));
        Collections.sort(list);
        generateSubsets(ans, list, new ArrayList<>(), 0);
        return ans;
    }

    public void generateSubsets(ArrayList<ArrayList<Integer>> ans, ArrayList<Integer> A, ArrayList<Integer> sub, int i){
        ans.add(new ArrayList<>(sub));
        for(int j=i; j<A.size(); j++){
            sub.add(A.get(i));
            generateSubsets(ans, A, sub, j+1);
            sub.remove(sub.size()-1);
        }
    }

    public ArrayList<Integer> solve(ArrayList<Integer> A, ArrayList<Integer> B) {
        Map<Integer, Integer> freqMap = new HashMap<Integer, Integer>();

        for(int i=0; i<A.size(); i++){
            System.out.println(freqMap.get(A.get(i)));
            //System.out.println(freqMap.getOrDefault(freqMap.get(A.get(i)),0));
            freqMap.put(A.get(i), freqMap.getOrDefault(A.get(i),0)+1);
        }

        //freqMap.size()
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0; i<B.size(); i++){
            if(freqMap.containsKey(B.get(i))){
                list.add(freqMap.get(B.get(i)));
            }else{
                list.add(0);
            }
        }

        return list;
    }

    public ArrayList<Integer> commonElements(ArrayList<Integer> A, ArrayList<Integer> B) {
        // Just write your code below to complete the function. Required input is available to you as the function arguments.
        // Do not print the result or any output. Just return the result via this function.

        Map<Integer, Integer> freqA = new HashMap<Integer, Integer>();
        for(int i=0; i<A.size(); i++){
            freqA.put(A.get(i), freqA.getOrDefault(A.get(i),0)+1);
        }

//        Map<Integer, Integer> freqB = new HashMap<Integer, Integer>();
//        for(int i=0; i<B.size(); i++){
//            freqB.put(B.get(i), freqB.getOrDefault(B.get(i),0)+1);
//        }

        ArrayList<Integer> list = new ArrayList<>();
        //int n = freqA.size() > freqB.size() ? freqA.size() : freqB.size();

        for(int i=0; i<B.size(); i++){
            if(freqA.containsKey(B.get(i))){
                list.add(B.get(i));
            }
        }
        return list;
    }

    public static void main(String[] args) {
//        C obj = new C();
//        System.out.println(obj.d1);
//        System.out.println(obj.d);
//        obj.fun1();
//        obj.fun();
//        obj.sfun();

        Client c = new Client();
        ArrayList<Integer> A = new ArrayList<>();
        A.add(1);
        A.add(2);
        A.add(1);
        A.add(1);

        ArrayList<Integer> B = new ArrayList<>();
        B.add(1);
        B.add(2);

        c.solve(A, B);
//        ArrayList<ArrayList<Integer>> output = c.subsetsWithDup(A);
//
//        Map<Integer, Integer> frequencyMap = new HashMap<>();
//        for(int i=0; i<A.size(); i++){
//            frequencyMap.put(A.get(i), frequencyMap.getOrDefault(A.get(i),0)+1);
//        }
//
//        Set<Integer> set = frequencyMap.keySet();
//        Collections.emptySortedSet();
//        for(ArrayList<Integer> sub: output){
//            System.out.println("------");
//            for(Integer i: sub){
//                System.out.println(i);
//            }
//        }

    }
}
