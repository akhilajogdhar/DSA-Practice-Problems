import java.sql.SQLOutput;
import java.util.ArrayList;

public class Scaler6 {
    public Long subarraySum(ArrayList<Integer> A) {
        Long sum= 0L;
        for(int i=0;i<A.size();i++){
            Long count = (long) ((i+1)*(A.size()-i));
            sum += A.get(i) * count;
        }
        return sum;
    }

    public static int maxSubarray(int A, int B, ArrayList<Integer> C) {
        long maxSum=Integer.MIN_VALUE;

        for(int i=0;i<A;i++){
            long sum=0L;
            for(int j=i;j<A;j++) {
                sum += (long) C.get(j);
                System.out.println("Array ele: " + C.get(j));

                System.out.println("Sum for each subarray: " + sum);

                if (sum > maxSum && sum <= (Long.valueOf(B).intValue()))
                    maxSum = sum;
            }
        }

        return maxSum == Integer.MIN_VALUE ? 0: Long.valueOf(maxSum).intValue();
    }

    public static int subArraySumOfGivenLength(ArrayList<Integer> A, int B, int C) {
        //4,3,2,6,1
        int n=A.size();

        if(n==1 && A.get(0) ==C)
            return 1;
        int ans=0; long sum=0L;
        for(int i=0;i<B;i++){
            sum += (long)A.get(i);
        }

        int st=1, end=B;
        while(end<n){
            sum = sum - A.get(st-1)+ A.get(end);

            if(sum == C)
                ans = 1;
            st++; end++;
        }
        return ans;
    }

    public static int goodSubArray(ArrayList<Integer> A, int B) {
        int goodSubArrays=0;
        int n=A.size();
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++){
                sum += A.get(j);
                int len = (j+1)-i;
                if(len%2 ==0){
                    System.out.println("even:"+ i +":"+j+" length:"+len);
                    if(sum<B)
                        goodSubArrays++;
                }else{
                    System.out.println("Odd:" +i +":"+j+" length:"+len);
                    if(sum>B)
                        goodSubArrays++;
                }
            }
            System.out.println("outside loop:"+sum);
        }

        return goodSubArrays;
    }

    public static int subArrayCount(ArrayList<Integer> A, int B) {
        int subArrayCount=0;
        //int sum=0;

        for(int i=0;i<A.size();i++){
            int sum=0;
            for(int j=i;j<A.size();j++){
                sum +=A.get(j);

                if(sum<B)
                    subArrayCount++;
            }
        }
        return subArrayCount;

    }

    public static void main(String[] args) {
        ArrayList<Integer> A = new ArrayList<>();
//        A.add(4);
//        A.add(3);
//        A.add(2);
//        A.add(5);
//        A.add(6);
        A.add(1);
        A.add(2);
        A.add(3);
        A.add(4);
        A.add(5);

        //System.out.println(maxSubarray(5,12, A));
        //int ans = subArraySumOfGivenLength(A,3, 11);
        //System.out.println(subArrayCount(A,10));
        System.out.println(goodSubArray(A,4));
    }
}
