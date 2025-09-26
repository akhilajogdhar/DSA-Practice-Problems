import java.util.Arrays;
import java.util.Comparator;

public class MaxJobsGreedy {
    public int solve(int[] A, int[] B) {
        //Sort based on endTime of jobs
        Pair4[] pair = new Pair4[A.length];
        for(int i=0; i<A.length; i++){
            pair[i] = new Pair4(A[i], B[i]);
        }
        //System.out.println(pair.length);

        Arrays.sort(pair, new Comparator<Pair4>(){

            @Override
            public int compare(Pair4 p1, Pair4 p2){
                return p2.endTime-p1.endTime;
            }
        });

        int count=1, lastJobEndTime=B[0];
        for(int i=1; i<pair.length; i++){
            if(pair[i].startTime >= lastJobEndTime){
                count++;
                lastJobEndTime = pair[i].endTime;
            }
        }
        return count;
    }
}

class Pair4  implements Comparable<Pair4>{
    int startTime;
    int endTime;

    public Pair4(int sTime, int eTime){
        this.startTime = sTime;
        this.endTime = eTime;
    }


    @Override
    public int compareTo(Pair4 o) {
        return this.endTime-o.endTime;
    }
}
