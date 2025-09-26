public class findMaxWindow {

    public int maxWindow(int[] A, int B){
        int low = 0, high = A.length;

        long[] pSum = new long[A.length];

        pSum[0] = A[0];
        for(int i=1; i<A.length; i++){
            pSum[i] = A[i]+pSum[i-1];
        }

        while(low <= high){
            int mid = (low +(high-low))/2;

            if(checkVal(A, B, mid, pSum)==true){
                low = mid+1;
            }else{
                high = mid-1;
            }
        }

        return low-1;
    }

    public boolean checkVal(int[] A, int B, int mid, long[] pSum){
        int st=0, end=mid-1;

        while(end<A.length){
            long sum = 0;

            if(st==0)
                sum = pSum[end];
            else
                sum = pSum[end]-pSum[st];

            if(sum>B)
                return false;

            st++;
            end++;
        }

        return true;
    }
}
