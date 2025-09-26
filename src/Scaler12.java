import java.util.*;

public class Scaler12 {
    public static int longestConsecutiveOnes(String A) {
        int longestConsecutiveOnes=0, count=0, totalOnes=0;
        for(int i=0; i<A.length(); i++){
            if(A.charAt(i)=='0'){
                count++;
            }else
                totalOnes++;
        }
        if(count == A.length())
            return 0;

        for(int i=0; i<A.length(); i++){
            if(A.charAt(i)=='0'){
                int left=0, j=i-1;
                while(j>=0 && A.charAt(j)!='0'){
                    left++;
                    j--;
                }

                int right = 0, k= i+1;
                while(k<A.length() && A.charAt(k)!='0'){
                    right++;
                    k++;
                }

                int value=0;
                if(left+right == totalOnes)
                    value = left+right;
                else
                    value = left+right+1;

                longestConsecutiveOnes = longestConsecutiveOnes > value ? longestConsecutiveOnes : value;
            }
        }
        return longestConsecutiveOnes;
    }

    public static int[][] solve(int[][] A) {
        int[] r = new int[A.length];
        int[] c = new int[A[0].length];

        for(int i=0;i<A.length; i++){
            for(int j=0; j<A[0].length; j++){
                if(A[i][j]==0){
                    r[i] = 1;
                    c[j] = 1;
                }
            }
        }

        for(int i=0; i<r.length; i++){
            System.out.println(r[i]);
        }
        System.out.println("Now printing col values");
        for(int i=0; i<c.length; i++){
            System.out.println(c[i]);
        }

        for(int i=0;i<A.length; i++){
            for(int j=0; j<A[0].length; j++){
                if(r[i] == 1 || c[j] ==1){
                    A[i][j] = 0;
                }
            }
        }
        return A;
    }

    public static int majorityElement(final int[] A) {
        int majorityEle = A[0], count=1;
        for(int i=1; i<A.length; i++){
            if(count==0){
                majorityEle = A[i];
                count=1;
            }else if(A[i]==majorityEle){
                count++;
            }else{
                count--;
            }
        }

        int frequency=0;
        for(int i=0; i<A.length; i++){
            if(A[i]==frequency)
                majorityEle++;
        }
        if(frequency > A.length/2)
            return majorityEle;
        else
            return -1;
    }

    public int repeatedNumber(int[] A) {
        //Arrays.stream(A).boxed().mapToInt(i->(int)i).toArray();
        int majorityEle = A[0], count = 1;
        for(int i=1; i<A.length; i++){
            if(count == 0){
                majorityEle = A[i];
                count = 1;
            }else if(A[i] == majorityEle){
                count++;
            }else{
                count--;
            }
        }

        int frequency = 0;
        for(int i=0; i<A.length; i++){
            if(A[i]==majorityEle){
                frequency++;
            }
        }
        if(frequency>(A.length/3))
            return majorityEle;
        else
            return -1;

    }

    public static void main(String[] args) {
        //String A = "111111111111111111110";

        String A = "1111100";
        //Collections.sort(A);
        int B = 3245;

        ArrayList<Integer> product = new ArrayList<>();

        while(B>0){
            int rem = B % 10;
            product.add(rem);
            B = B/10;
        }
        Set<Integer> productSet = new HashSet<>();
        for(int i=0;i<product.size(); i++){
            for(int j=i; j< product.size(); j++){
                int st =i, end =j;
                int productVal = 1;
                for(int k=st; k<=end; k++){
                    System.out.println("Start & end:"+st+":"+end+" product add val:"+product.get(k));

                    productVal = productVal * product.get(k);
                    if(!productSet.contains(productVal)){
                        productSet.add(productVal);
                    }else
                        System.out.println("0");

                }
            }
        }

        //System.out.println(B);
        //System.out.println(longestConsecutiveOnes(A));

//        int[][] A = {{1,2,3,4}, {5,6,7,0}, {9,2,0,4}};
//        int[][] out = solve(A);
//        System.out.println("printing output");
//        for(int i=0; i<out.length; i++){
//            for(int j=0; j<out[0].length; j++){
//                System.out.println(out[i][j]);
//            }
//        }
    }
}
