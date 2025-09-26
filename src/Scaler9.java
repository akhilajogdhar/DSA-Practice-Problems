import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Scaler9 {
    public static int solve(int[] A) {
        int ans=0, greaterEle=0;
        Integer[] arr = Arrays.stream(A).boxed().toArray(Integer[]::new);
        Arrays.sort(arr, Collections.reverseOrder());

//        for(int i=0;i<A.length;i++){
//            System.out.print(arr[i]+",");
//        }
        //{-1,-2,0,0,0,-3};
        for(int i=1;i<arr.length;i++){
            if(arr[i] != arr[i-1]){
                greaterEle = i;
                System.out.println("A[i]"+arr[i]+" Greater ele:"+greaterEle);
            }
            else if(arr[i] == arr[i-1]){
                greaterEle = greaterEle;
                System.out.println("A["+i+"] :"+arr[i]+" Greater ele:"+greaterEle);
            }

            if(arr[i]==greaterEle){
                ans++;
                System.out.println("IN ans:"+arr[i]+ " at ith position "+ i);
            }

        }
        if(arr[0]==0)
            ans++;

        return ans>0?ans:-1;
    }

    public static int kthsmallest(final int[] A, int B) {
        for(int i=0;i<B;i++) {
            int minIndex = i;
            for (int j = i + 1; j < A.length; j++) {
                if (A[j] < A[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                int temp = A[i];
                A[i] = A[minIndex];
                A[minIndex] = temp;
            }
        }
        return A[B-1];
    }

    public static int kthsmallestlist(List<Integer> A, int B) {
        for(int i=0;i<B;i++) {
            int minIndex = i;
            for (int j = i + 1; j < A.size(); j++) {
                if (A.get(j) < A.get(minIndex)) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Collections.swap(A, i, minIndex);
            }
        }
        return A.get(B-1);
    }

//    public static void decimalToBinary(int n){
//        String s ="Test";
//        s.length()
//        while(n>0){
//            int rem = n%10;
//        }
//    }

    public static String addBinary(String A, String B) {
        StringBuilder answer = new StringBuilder();
        int n1 =A.length()-1, n2=B.length()-1,carry=0;
        while(n1 >=0 || n2>=0 ){
            System.out.println("A len"+n1+" B len"+n2);
            int sum =carry;
            if(n1>=0) sum += A.charAt(n1)-'0';
            if(n2>=0) sum += B.charAt(n2)-'0';
            //sum = sum+ carry;
            int rem = sum % 2;
            carry = sum/2;
            answer.append(rem);
            n1--;
            n2--;

        }
        if(carry !=0) answer.append(carry);
        System.out.println(answer.reverse().toString());
        return answer.reverse().toString();
    }

    public static void main(String[] args) {
        //int A[] =//{-4,7,5,3,5,-4,2,-1,-9,-8,-3,0,9,-7,-4,-10,-4,2,6,1,-2,-3,-1,-8,0,-8,-7,-3,5,-1,-8,-8,8,-1,-3,3,6,1,-8,-1,3,-9,9,-6,7,8,-6,5,0,3,-4,1,-10,6,3,-8,0,6,-9,-5,-5,-6,-3,6,-5,-4,-1,3,7,-6,5,-8,-5,4,-3,4,-6,-7,0,-3,-2,6,8,-2,-6,-7,1,4,9,2,-10,6,-2,9,2,-4,-4,4,9,5,0,4,8,-3,-9,7,-8,7,2,2,6,-9,-10,-4,-9,-5,-1,-6,9,-10,-1,1,7,7,1,-9,5,-1,-3,-3,6,7,3,-4,-5,-4,-7,9,-6,-2,1,2,-1,-7,9,0,-2,-2,5,-10,-1,6,-7,8,-5,-4,1,-9,5,9,-2,-6,-2,-9,0,3,-10,4,-6,-6,4,-3,6,-7,1,-3,-5,9,6,2,1,7,-2,5};
                //{-1,-2,0,0,0,-3};

        int A[] = {74,90,85,58,69,77,90,85,18,36};
//        System.out.println(kthsmallest(A,1));
        ArrayList<Integer> B = new ArrayList<>();
        B.add(74);
        B.add(90);
        B.add(85);
        B.add(58);
        B.add(69);
        B.add(77);
        B.add(90);
        B.add(85);
        B.add(18);
        B.add(36);
        //System.out.println(kthsmallestlist(B,1));

        //String s = addBinary("100","11");
        //System.out.println(s);
        char ch = 'B'-'A'+'a';
        System.out.println(ch);
        char ch1 = 'g'-'a'+'A';
        System.out.println(ch1);
        String str2= "ansjdbfsf";
        str2 = str2 + "hi";
        str2.subSequence(2,7);
        String str = "a"+2*3;
        System.out.println(str);

        int x = 'a';
        System.out.println(x);

       //System.out.println(solve(A));
    }
}
