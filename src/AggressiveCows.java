import java.util.Arrays;

public class AggressiveCows {

    public int findLargestMinDistance(int[] A, int cows){
        int n= A.length;

        Arrays.sort(A);

        int low=0;
        for(int i=1; i<A.length; i++){
            low = Math.min(low, Math.abs(A[i]-A[i-1]));
        }

        int high = A[A.length-1]-A[0];

        int ans=0;
        while(low<=high){
            int mid = (low + (high-low))/2;

            if(checkVal(A, cows, mid)==true){
                low = mid+1;
                ans = mid;
            }else{
                high = mid-1;
            }

        }
        return ans;
    }

    public boolean checkVal(int[] A, int cows, int dist){
        int last_placed=A[0];
        int count=1;

        for(int i=1; i<A.length; i++){
            if(A[i]-last_placed >= dist){
                count++;
                last_placed = A[i];

                if(count==cows)
                    return true;
            }
        }

        return false;
    }
}
