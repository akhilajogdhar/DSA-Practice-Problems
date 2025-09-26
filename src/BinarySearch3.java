import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BinarySearch3 {

    public int paint(int A, int B, int[] C) {

        int max = Integer.MIN_VALUE;
        long sum = 0;

        for(int i=0; i<C.length; i++){
            max = C[i] > max ? C[i] : max;
            sum += C[i];
        }
        System.out.println("max:"+max+" sum:"+sum);
        System.out.println(1000000* 1000000);
        long low=(long)max*B, high=sum*B;
        System.out.println("low:"+low+" high:"+high);
        long ans=high;
        int mod = 10000003;

        while(low <= high){
            long mid = low +(high-low)/2;
            System.out.println("mid:"+mid);

            //mid = mid%mod;
            if(checkAllocation(A, B, C, mid)==true){
                ans = mid%mod;
                high = mid-1;
            }else{
                low = mid+1;
            }
        }

        return (int)ans%mod;
    }

    public boolean checkAllocation(int A, int B, int[] C, long time){
        int painter=1;
        long time_left = time;

        for(int i=0; i<C.length; i++){
            long s = (long)C[i] * B;
            if(s>time ){
                return false;
            }

            if(s<=time_left){
                time_left = time_left - s;
            }else{
                painter++;
                time_left = time - s;
            }

        }
        System.out.println(painter<=A);
        return painter<=A;
    }
    public static void main(String[] args) {
        //ArrayList c = new ArrayList<>(Arrays.asList(1000000, 1000000));
        //int c= 3;
        int[] c = {1000000, 1000000};
        BinarySearch3 bs = new BinarySearch3();
        int b = bs.paint(1, 1000000, c);
        System.out.println(b);
    }

    public double findMedianSortedArrays(final List<Integer> a, final List<Integer> b) {
        int n = a.size();
        int m = b.size();

        if(n > m)
            return findMedianSortedArrays(b,a);



        int n1 = n < m ? n : m ;

        int l=0, h=n;

        while(l <= h){
            int midA = l+(h-l)/2;
            int midB = (n+m+1)/2 - midA;


            int max_leftA = (midA==0) ? Integer.MIN_VALUE : a.get(midA-1);
            int min_rightA = (midA==n) ? Integer.MAX_VALUE : a.get(midA);

            int max_leftB = (midB==0) ? Integer.MIN_VALUE : b.get(midB-1);
            int min_rightB = (midB==m) ? Integer.MAX_VALUE : b.get(midB);

            if((max_leftA <= min_rightB) && (max_leftB <= min_rightA)){
                if((n+m) % 2 == 0){
                    return (Integer.max(max_leftA, max_leftB) + Integer.min(min_rightA, min_rightB))/2.0;
                }
                else{
                    return Integer.max(max_leftA, max_leftB);
                }
            }else if(max_leftA > min_rightB){
                h = midA-1;
            }else{
                l = midA+1;
            }
        }

        return -1;
    }


    public int solve(int A, int B, int[][] C) {

        for(int i=0; i<C.length; i++){
            Arrays.sort(C[i]);
        }

        int ans=0;
        for(int i=0; i<A-1; i++){

            for(int j=0; j<B; j++){
                int low=0, high=B-1;
                int ele = C[i][j];

                int upper_bound = B-1, lower_bound = 0;

                while(low <= high){
                    int mid = low + (high-low)/2;

                    if(C[i+1][mid] == ele){
                        return 0;
                    }else if(C[i+1][mid] < ele){
                        lower_bound = mid;
                        low = mid+1;
                    }else{
                        upper_bound = mid;
                        high = mid-1;
                    }
                }

                ans = Math.min(ans, Math.min(Math.abs(ele-C[i+1][upper_bound]), Math.abs(ele-C[i+1][lower_bound])));

                if(ans == 0)
                    return 0;
            }

        }

        return ans;
    }
}
