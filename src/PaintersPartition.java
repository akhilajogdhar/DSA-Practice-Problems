import javax.swing.*;

public class PaintersPartition {

    public int checkPainters(int painters, int time, int[] A){
        int max=Integer.MIN_VALUE, sum=0;

        for(int i=0; i<A.length; i++){
            sum += A[i];
            max = Math.max(max, A[i]);
        }

        int low = max, high=sum;
        int ans=0;

        while(low <= high){
            int mid = (low+(high-low))/2;

            if(checkVal(A, painters, time, mid)==true){
                ans = mid;
                high = mid-1;
            }else{
                low = mid+1 ;
            }
        }

        return ans;
    }

    public boolean checkVal(int[] A, int painters, int time, int mid){
        int time_available = mid;
        int p=1;

        for(int i=0; i<A.length; i++){
            int time_taken = A[i]*time;

            if(time_taken>mid)
                return false;

            if(time_taken <= time_available){
                time_available = time_available - time_taken;
            }else{
                p++;
                time_available = mid - time_taken;
            }


        }

        return (p<= painters);









//        int time_available = mid;
//        int p=1;
//
//        for(int i=0; i<A.length; i++){
//
//            int time_taken = A[i]*time;
//            if(time_taken > mid){
//                return false;
//            }
//
//            if(time_taken <= time_available){
//                time_available = time_available - time_taken;
//            }else{
//                p++;
//                time_available = mid - time_taken;
//            }
//        }
//
//        if(p <= painters)
//            return true;
//        else
//            return false;
    }
}
