import java.util.ArrayList;
import java.util.Arrays;

public class ContestPractice {
    public static int subArrMaxSum(int[] A){
        int currSum=0, maxSum=Integer.MIN_VALUE;

        for(int i=0;i<A.length; i++){
            currSum += A[i];

            if(maxSum<currSum)
                maxSum=currSum;

            if(currSum<0)
                currSum=0;
        }
        return maxSum;
    }

    public static int rainWaterTapping(int[] A){
        int n = A.length;
        int[] lmax= new int[n];
        int[] rmax= new int[n];
        int ans=0;

        lmax[0] = A[0];
        for(int i=1;i<A.length; i++){
            lmax[i] = lmax[i-1] > A[i] ? lmax[i-1] : A[i];
        }

        rmax[n-1] = A[n-1];
        for(int i=n-2;i>=0; i--){
            rmax[i] = rmax[i+1] > A[i] ? rmax[i+1] : A[i];
        }

        int water=0;
        for(int i=0; i<A.length; i++){
            water = Math.min(lmax[i], rmax[i]) - A[i];

            if(water>0)
                ans += water;
        }
        return ans;
    }

    public static int[] multipleQueries(int[] A, int[][] B){
        for(int i=0;i<B.length; i++){
            int start = B[i][0], end = B[i][1], val = B[i][2];

            A[start] = A[start]+val;

            if(end<A.length-1)
                A[end+1]=A[end+1]-val;
        }

        for(int i=1; i<A.length; i++){
            A[i] += A[i-1];
        }

        return A;
    }

    public static boolean searchInSortedMatrix(int[][] A, int ele){
        int n=A.length, m=A[0].length;
        int i=0, j=m-1;
        while(i<n && j>=0){
            if(A[i][j]==ele){
                return true;
            }else if(A[i][j]>ele){
                j--;
            }else
                i++;
        }
        return false;
    }

    public static void printBoundaryEle(int[][] A){
        int k=0, j=0;
        int n=A.length, m=A[0].length;
        for(int i=1; i<n-1; i++){
            System.out.println(A[k][j]);
            j++;
        }
        for(int i=1; i<n-1; i++){
            System.out.println(A[k][j]);
            k++;
        }
        for(int i=1; i<n-1; i++){
            System.out.println(A[k][j]);
            j--;
        }
        for(int i=1; i<n-1; i++){
            System.out.println(A[k][j]);
            k--;
        }
    }

    public static void printSpiralMatrix(int[][] A){
        int n=A.length, m=A[0].length;
        int k=0, j=0;
        while(n>1){
            for(int i=1; i<n-1; i++){
                System.out.println(A[k][j]);
                j++;
            }
            for(int i=1; i<n-1; i++){
                System.out.println(A[k][j]);
                k++;
            }
            for(int i=1; i<n-1; i++){
                System.out.println(A[k][j]);
                j--;
            }
            for(int i=1; i<n-1; i++){
                System.out.println(A[k][j]);
                k--;
            }
            k=k+1;
            j=j+1;
            n = n-2;
        }

        if(n==1)
            System.out.println(A[k][j]);
    }

    public static int rowWithMaxOnes(int[][] A){
        int n=A.length, m=A[0].length;
        int i=0, j=m-1, ans=0;
        while(i<n && j>=0){
            while(A[i][j]==1 && j>=0){
                j--;
                ans = i;
            }
            i++;
        }
        return ans;
    }

    public static int sumOfSubMatrices(int[][] A){
        int ans=0, n=A.length, m=A[0].length;
        for(int i=0;i<n; i++){
            for(int j=0; j<m; j++){
                int contribution = ((i+1)*(j+1)) *((n-i)*(m-j));
                ans += A[i][j]*contribution;
            }
        }
        return ans;
    }

    public static int firstMissingNaturalNumber(int[] A){
        for(int i=0; i<A.length; i++){
            if(A[i]<0)
                A[i] = A.length+2;
        }
        for(int i=0; i<A.length; i++){
            int ele = Math.abs(A[i]);
            if(ele>=1 && ele<=A.length){
                int index = ele-1;
                A[index] = -1*(Math.abs(A[i]));
            }
        }

        for(int i=0; i<A.length; i++){
            if(A[i]>0)
                return i+1;
        }
        return A.length+1;
    }

    public static int maximumPair(int[] A){
        int ans=0;

        for(int i=31; i>=0; i--){
            int count = 0;

            //check total set bits count
            for(int j=0; j<A.length; j++){
                if((A[j]&(1<<i))>0)
                    count++;
            }

            //count>2, set the bit
            if(count>=2){
                ans = (ans|(1<<i));

                //if bits are 0 for array ele then make ele as 0 (wont be considered for next iteration)
                for(int j=0; j<A.length; j++){
                    if((A[j]&(1<<i))==0)
                        A[j]=0;
                    }
            }
        }
        return ans;
    }

    public int subArraySum(int[] A) {
        int N = A.length;
        long total_subarrays = (long) N * (N+1) / 2;
        int mod = (int) 1e9 + 7;
        long count_subarray_with_one = 0;
        long final_ans = 0;

        for( int i=0; i<31; i++ ) {
            long total_subarray_with_consecutive_zeros = 0;
            long consecutive_zeros = 0;


            for( int j=0; j<N; j++ ) {
                if ((A[j]&(1<<i)) == 0) {

                    consecutive_zeros += 1;
                }
                else {
                    total_subarray_with_consecutive_zeros += ( consecutive_zeros * (consecutive_zeros + 1) / 2 );

                    consecutive_zeros = 0;
                }
            }
            total_subarray_with_consecutive_zeros +=  ( consecutive_zeros * (consecutive_zeros + 1) / 2 ) ;
            count_subarray_with_one = total_subarrays - total_subarray_with_consecutive_zeros;
            final_ans +=  count_subarray_with_one * (1 << i) ;
        }
        return  (int) (final_ans % mod) ;
    }



    public static int findOneSingleNumber(int[] A){
        //Approach 1
        /* int xorAll=0;

        for(int i=0; i<A.length; i++){
            xorAll ^= A[i];
        }
        return xorAll; */

        //Approach 2, count all bits and check count is odd and if yes set the bit in ans
        int ans=0;
        for(int i=0; i<32; i++){
            int count =0;
            for(int j=0; j<A.length; j++){
                if((A[j]&(1<<i))>0)
                    count++;
            }

            if((count&1)==1)
                ans = (ans|(1<<i));
        }
        return ans;
    }

    public static int[] findTwoSingleNumber(int[] A){
        int[] ans = new int[2];

        int xor = 0;
        for(int i=0; i<A.length; i++){
            xor ^= A[i];
        }

        int index=0;
        for(int i=0; i<32; i++){
            if((xor&(1<<i))!=0){
                index=i;
                break;
            }
        }

        int set=0, unset=0;

        for(int j=0; j<A.length; j++){
            if((A[j]&(1<<index))>0)
                set ^= set;
            else
                unset ^= unset;
        }


        ans[0]= set;
        ans[1] = unset;

        return ans;
    }
    //Flip 1's or 0's and get maximum consecutive one's
    public static int[] flip(String A){
        int leftIndex=0, rightIndex=0, currSum=0, maxSum=0;
        int[] ans = new int[2];

        for(int i=0; i<A.length(); i++) {
            if (A.charAt(i) == '1')
                currSum = currSum - 1;
            else
                currSum = currSum + 1;


            if (currSum > maxSum) {
                maxSum = currSum;
                ans[0] = leftIndex+1;
                ans[1] = rightIndex+1;
            }
            if(currSum<0){
                currSum=0;
                leftIndex = i+1;
                rightIndex = i+1;
            }else{
                rightIndex++;
            }
        }
        if(maxSum==0)
            return new int[0];
        else
            return ans;
    }

    public static int[] nextPermutation(int[] A){
        int i=-1, j=0;

        //traverse from back ans check ele smaller than next ele
        for(i=A.length-2; i>=0; i--){
            if(A[i]<A[i+1])
                break;
        }

        if(i==-1){
            reverseArr(A, 0, A.length-1);
            return A;
        }

        for(j=A.length-1; j>i; j--){
            if(A[j]>A[i]){
                swap(A, i, j);
                break;
            }
        }

        reverseArr(A, i+1, A.length-1);
        return A;
    }

    public static void swap(int[] A,int i, int j){
        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }

    public static void reverseArr(int[] A, int start, int end){
        while(start<end){
            swap(A, start, end);
            start++;
            end--;
        }
    }

    public static int[] find2MissingNumbers(int[] A){
        int[] ans = new int[2];
        int val=A[0];
        //xor of all given arr ele
        for(int i=1; i<A.length; i++){
            val ^= A[i];
        }

        //xor with N+2 ele
        int expected=0, j=1;
        while(j<=A.length+2){
            expected ^= j;
            j++;
        }

        //difference gives xor of 2 missing ele
        int diff = expected^val;

        //to separate them divide t set & unset
        //first find index on which to separate

        int index=-1;
        for(int i=0; i<32; i++){
            if((diff&(1<<i))>0){
                index=i;
                break;
            }
        }

        //now based on index, segregate to set & unset
        int set=0, unset=0;
        for(int i=0; i<A.length; i++){
            if((A[i]&(1<<index))>0)
                set^= A[i];
            else
                unset^=A[i];
        }

        //now segregate 1 to N+2 ele
        for(int i=1; i<=A.length+2; i++){
            if((i&(1<<index))>0)
                set^=i;
            else
                unset^=i;
        }

        return new int[]{set, unset};
    }

    public static int kthSymb(int A, int B) {
        String s = "0";
        String ans = symbolsRep(A-1, s);

        System.out.println("skdb"+ans.charAt(B));
        int k = ans.charAt(B);
        return k-'0';
    }

    public static String symbolsRep(int A, String s){
        if(A==1)
            return "0";
        s.replace("0", "01");
        s.replace("1", "10");

        return s;

    }
    public static void main(String[] args) {
//        int[] A= {-2,3,4,-1,5,-10,2};
//        System.out.println(subArrMaxSum(A));

//        int[] A= {2, 1, 3, 2, 1, 2, 4, 3, 2, 1, 3, 1};
//        System.out.println(rainWaterTapping(A));

//        int[] A= {0,0,0,0,0,0,0};
//        int[][] C= {{1, 3, 2},{2,5,3},{5,6,-1}};
//        int[] B = multipleQueries(A, C);
//        for(int i=0; i<B.length; i++){
//            System.out.println(B[i]);
//        }

        System.out.println(kthSymb(4,4));

    }
}
