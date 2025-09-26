import java.util.ArrayList;
import java.util.HashMap;

public class Assignment1 {

    public static ArrayList<Integer> getSubArray(ArrayList<Integer> A){
        ArrayList<Integer> ans = new ArrayList<>();

        HashMap<Integer, FrePair> map = new HashMap<>();

        int maxFreq = 1;
        int maxFreqVal = A.get(0);
        int si = 0;
        int maxFreqLen = 1;
        map.put(A.get(0), new FrePair(A.get(0),0,0));

        for(int i=1; i<A.size(); i++){
            int value = A.get(i);


            if(map.containsKey(value)){
                FrePair p= map.get(value);

                p.frequency++;
                p.laIndex = i;
                int len = i-p.stIndex+1;

                if(p.frequency>maxFreq){
                    maxFreq = p.frequency;
                    maxFreqVal = value;
                    si = p.stIndex;
                    maxFreqLen = len;
                }else if(p.frequency == maxFreq && len < maxFreqLen){
                    maxFreqVal = value;
                    maxFreq = p.frequency;
                    si = p.stIndex;
                    maxFreqLen = len;
                }else if(p.frequency == maxFreq && len == maxFreqLen && p.stIndex < si){
                    maxFreqVal = value;
                    maxFreq = p.frequency;
                    si = p.stIndex;
                }
            }
            else {
                    map.put(A.get(i), new FrePair(A.get(i),i, i));
                }
            }

            int en = maxFreqLen + si - 1;

            for(int i=si; i<=en; i++){
                ans.add(A.get(i));
                System.out.println(A.get(i));
            }

        return ans;
    }

    public static void main(String[] args) {
        ArrayList<Integer> A = new ArrayList<>();
        A.add(6);
        A.add(3);
        A.add(3);
        A.add(6);
        A.add(7);
        A.add(8);
        A.add(7);
        A.add(3);
        A.add(7);

        getSubArray(A);
    }
}
