import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class LargestNumsComparator {

    public String largestNumber(ArrayList<Integer> A) {

        Collections.sort(A, new Comparator<Integer>(){
            @Override
            public int compare(Integer a, Integer b){
                String s1 = String.valueOf(a) + String.valueOf(b);
                String s2 = String.valueOf(b) + String.valueOf(a);

                System.out.println(s1+":"+s2);
                System.out.println(s2.compareTo(s1));

                if(Integer.parseInt(s1)>Integer.parseInt(s2))
                    return -1;
                else
                    return 1;
//                if(s1.compareTo(s2))
//                    return -1;
//                else
//                    return 1;
                //return s2.compareTo(s1);
            }
        });

        StringBuilder ans = new StringBuilder();

        for(int i=0; i<A.size(); i++){
            ans.append(A.get(i));
        }

        if(ans.charAt(0)=='0')
            return "0";

        return ans.toString();
    }

    public static void main(String[] args) {
        LargestNumsComparator ll = new LargestNumsComparator();
        ArrayList<Integer> A = new ArrayList<>();
        A.add(3);
        A.add(30);
        A.add(34);
        A.add(5);
        A.add(9);
        ll.largestNumber(A);
    }
}
