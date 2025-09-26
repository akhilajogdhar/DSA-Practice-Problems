import java.util.*;

public class HashingTopic {
    public String name;
    public int age;
    public int firstRepeatingElement(ArrayList<Integer> A) {
        HashMap<Integer, Integer> map = new HashMap<>();


//        Set<Integer> set = new HashSet<>();
//
//        for(int i=0; i<A.size(); i++){
//            if(!set.contains(A.get(i))){
//                set.add(A.get(i));
//            }else
//                return A.get(i);
//        }
        Iterator<Map.Entry<Integer, Integer>> itr = map.entrySet().iterator();

        while(itr.hasNext())
        {
            Map.Entry<Integer, Integer> entry = itr.next();
            System.out.println("Key = " + entry.getKey() +
                    ", Value = " + entry.getValue());
        }
        //Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<A.size(); i++){
            map.put(A.get(i), map.getOrDefault(A.get(i),0)+1);
        }

        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            if(entry.getValue()>1){
                return entry.getKey();
            }
        }
        Map<Integer, Integer> m1 = new LinkedHashMap<>();
        return -1;
    }

    public int solve(int[] A) {
        int mod = 1000000007;
        if(A.length==1 && A[0]==0)
            return 1;
        long[] pfSum = new long[A.length];

        pfSum[0] = A[0];
        for(int i=1; i<A.length; i++){
            pfSum[i] = A[i] + pfSum[i-1];
        }

        HashMap<Long,Integer> map = new HashMap<Long, Integer>();
        map.put(0l, 1);

        long count=0;
        int k=0;
        for(int i=0; i<A.length; i++){
            if(map.containsKey(pfSum[i]-k)){
                count = count + map.get((pfSum[i]-k));
            }
            map.put(pfSum[i], map.getOrDefault(pfSum[i],0)+1);

        }
        return (int)count%mod;
    }
    public static void main(String[] args) {
        ArrayList<Integer> A = new ArrayList<>();
        A.add(10);
        A.add(5);
        A.add(3);
        A.add(5);
        A.add(4);
        A.add(6);
        A.add(3);
        HashingTopic h = new HashingTopic();
        System.out.println(h);
        h.age=10;
        h.name="A";
        HashingTopic h2 = new HashingTopic();
        System.out.println(h2);
        h2.age=20;
        h2.name="B";

        HashingTopic temp = h;
        h = h2;
        h2= temp;

        System.out.println(h.age);


        h.firstRepeatingElement(A);
    }
}
