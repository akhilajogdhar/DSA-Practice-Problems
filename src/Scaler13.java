import java.util.ArrayList;
import java.util.Collections;

public class Scaler13 {
    public static int trap(final int[] A) {
        int[] lmax = new int[A.length];
        int[] rmax = new int[A.length];

        lmax[0] = A[0];
        for(int i=1; i<A.length; i++){
            lmax[i] = lmax[i-1] > A[i] ? lmax[i-1] : A[i];
            System.out.println(lmax[i]);
        }

        rmax[A.length-1] = A[A.length-1];
        for(int i=A.length-2; i>=0; i--){
            rmax[i] = rmax[i+1] > A[i] ? rmax[i+1] : A[i];
            System.out.println(rmax[i]);
        }

        int water=0;
        for(int i=0; i<A.length; i++){
            int min = lmax[i] < rmax[i] ? lmax[i] : rmax[i];
            System.out.println("Min:"+min);
            water = water + (min-A[i]);
            System.out.println(water);
        }

        return water;
    }

    public int maxSubArray(final int[] A) {
        long maxSum = Long.MIN_VALUE,  sum=0;

        for(int i=0; i<A.length; i++){
            sum += A[i];
            maxSum = sum > maxSum ? sum: maxSum;

            sum = sum < 0? 0 : sum;
        }

        return Long.valueOf(maxSum).intValue();
    }

    public static int[] solve(int A, int[][] B) {

        int[] coins = new int[A];
        for(int i=0; i<B.length; i++){
            int L = B[i][0];
            int R = B[i][1];
            int P = B[i][2];

            coins[L-1] = coins[L-1] + P;
            if((R) < A)
                coins[R] = coins[R] - P;
        }

        int sum = 0;
        for(int i=0; i<A; i++){
            sum += coins[i];
            coins[i] = sum;
        }
        return coins;
    }

    public static void plusOne(int[] A) {
        int lastDigit = (A[A.length-1]+1)%10;
        int carry= (A[A.length-1]+1)/10;

        A[A.length-1] = lastDigit;

        int i=A.length-2;
        while(carry!=0 && i>=0){
            lastDigit = (A[i]+carry)%10;
            carry= (A[i]+carry)/10;
            A[i] = lastDigit;
            i--;
        }

        for(int j=0; j<A.length; j++){
            System.out.println(A[j]);
        }
         //return A;
    }

    public static void plusOneNew(int[] A) {
        int zeroCount=0;
        if(A[0]==0)
        {
            int i=0;
            while(A[i++]==0) zeroCount++;
        }
        System.out.println("zero count:"+zeroCount);
        A = reverseArr(A, zeroCount, A.length-1);

        for(int j=0; j<A.length; j++){

            System.out.println(A[j]);
        }

        System.out.println("---------------");
        ArrayList<Integer> list = new ArrayList<>();
        int newDigit = (A[0]+1)%10;
        int carry = (A[0]+1)/10;
        list.add(newDigit);
        int i=1;
        while(carry !=0 || i<A.length){
            newDigit = (A[i]+carry)%10;
            carry= (A[i]+carry)/10;
            list.add(newDigit);
            i++;
        }

        if(carry!=0) list.add(carry);

        //A = reverseArr(A);

        System.out.println("After reverse");
        for(int j=0; j<list.size(); j++){

            System.out.println(list.get(j));
        }
    }

    public static void plusOneList(ArrayList<Integer> A) {

            ArrayList<Integer> list = new ArrayList<>();

            int carry=0, newDigit=0;
            if(A.size() == 1){
                carry = (A.get(0)+1)/10;
                newDigit = (A.get(0)+1)%10;
                if(carry==1) list.add(carry);
                list.add(newDigit);
                System.out.println(list);
                //return list;
            }


            int zeroCount=0;
            if(A.get(0)==0)
            {
                int i=0;
                while(A.get(i)==0) {zeroCount++; i++; }
            }
            Collections.reverse(A);


            newDigit = (A.get(0)+1)%10;
            carry = (A.get(0)+1)/10;
            list.add(newDigit);

            int i=1;
        System.out.println(A.size()-zeroCount);
            while(i<A.size()-zeroCount){
                System.out.println(i);
                newDigit = (A.get(i)+carry)%10;
                carry= (A.get(i)+carry)/10;
                list.add(newDigit);
                i++;
            }

            if(carry!=0) list.add(carry);
            Collections.reverse(list);
            System.out.println(list);
            //return list;
        }


    public static int[] reverseArr(int[] A, int i, int j){
        //int i=0, j=A.length-1;
        while(i<j){
            int temp = A[i];
            A[i] = A[j];
            A[j] = temp;
            i++;
            j--;
        }
        return A;
    }
    public static void main(String[] args) {
    //int[] A = {0,0,1,2,3,9,9,9};
    ArrayList<Integer> A = new ArrayList<>();
//    A.add(0);
//    A.add(0);
//    A.add(1);
//    A.add(2);
    A.add(9);
    A.add(9);
        A.add(9);
        plusOneList(A);
            //{0,1,0,2,1,0,1,3,2,1,2,1};
       // System.out.println(trap(A));
    }
}
