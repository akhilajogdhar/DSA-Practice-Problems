import java.sql.SQLOutput;
import java.util.*;

public class InversionCount {
    int count=0;
    int mod=1000000007;
    public int solve(int[] A) {
        int low=0, high=A.length-1;

        mergeSort(A, low, high);
        System.out.println(count);
        return count;
    }

    public void mergeSort(int[] A, int low, int high){
        if(low >=  high){
            return;
        }
        int mid= (low+high)/2;
        mergeSort(A, low, mid);
        mergeSort(A, mid+1, high);
        merge(A, low, mid, high);
    }

    public int merge(int[] A, int low, int mid, int high){
        int[] C= new int[mid-low+1];
        for(int i=low; i<=mid; i++){
            System.out.println("---");
            System.out.println(A[i]);
            C[i-low] = A[i];
        }
        int[] B= new int[high-mid];
        int p=0;
        for(int i=mid+1; i<=high; i++){
            System.out.println("in second arr:"+A[i]);
            B[i-mid-1] = A[i];
        }
        //C = Arrays.copyOfRange(A, low, mid);

        //B = Arrays.copyOfRange(A, mid+1, high);

        int i=0, j=0, k=0;
        int n = C.length, m=B.length;

        System.out.println(n +":"+m);
        while(i<n && j<m){
            if(C[i]<=B[j]){
                A[k]=C[i];
                i++;
            }else{
                A[k]=B[j];
                j++;
                count = (count + (n-i))%mod;
            }
            k++;
        }

         while(i<n){
             A[k++] = C[i++];
         }

         while(j<m){
             A[k++] = B[j++];
         }
        return (int)count%mod;
    }

    public String largestNumber(ArrayList<Integer> A) {

        Collections.sort(A, new Comparator<Integer>(){
            @Override
            public int compare(Integer a, Integer b){
                String s1 = String.valueOf(a) + String.valueOf(b);
                String s2 = String.valueOf(b) + String.valueOf(a);

                return s2.compareTo(s1);
            }
        });

        StringBuilder ans = new StringBuilder();

        for(int i=0; i<A.size(); i++){
            ans.append(A.get(i));
        }

        if(ans.charAt(0)=='0')
            return "0";

        return ans.toString();
    }

    public ArrayList<Integer> wave(ArrayList<Integer> A) {
        Collections.sort(A, new Comparator<Integer>(){
            @Override
            public int compare(Integer a, Integer b){
                return a-b;
            }
        });

        for(int i=0; i<A.size(); i=i+2){
            swap(A.get(i), A.get(i+1));
            System.out.println(A.get(i));
        }

//        for(int i=0; i<A.size(); i++){
//            System.out.println(A.get(i));
//        }
        return A;
    }

    public void swap(int a, int b){
        int temp=a;
        a=b;
        b=temp;
    }

    public int factors(int N){
        int count=0;
        for(int i=1; i*i<=N; i++){
            if(N%i == 0){
                if(N/i == i){
                    count++;
                }
                else
                    count += 2;
            }
        }
        return count;
    }

    public int peakEle(ArrayList<Integer> A) {
        int l=0, r=A.size()-1;
        while(l<=r){
            int mid = (l + (r-l)/2);
            System.out.println(A.get(mid-1));
            if((mid==0 || A.get(mid-1)<A.get(mid))){
                if ((mid == A.size() - 1) || A.get(mid + 1) < A.get(mid)) {
                    System.out.println(mid);
                    return A.get(mid);
                }

            }

            if(mid==0 || A.get(mid-1)<A.get(mid))
                l=mid+1;
            else
                r=mid-1;
        }

        return -1;
    }

    public int solvepeak(int[] A) {

        int l=0, r=A.length-1;
        while(l<=r){
            int mid = (l + (r-l)/2);
            System.out.println(A[mid-1]);
            if((mid==0 || A[mid-1]<=A[mid]) && (mid == A.length-1 || A[mid+1]<=A[mid])){

                return A[mid];
            }



            if(mid==0 || A[mid-1]<A[mid])
                l=mid+1;
            else
                r=mid-1;
        }

        return -1;
    }

    public static void main(String[] args) {
        InversionCount c = new InversionCount();
        int[] A = {45,10,15,25,30};
        //Arrays.sort(A, );
        //c.solve(A);
        //Arrays.asList(3, 30, 34, 5, 9);
        ArrayList<Integer> B = new ArrayList<>(Arrays.asList(1, 100000, 100000));
        //B.add()
        //c.largestNumber(B);
        //c.wave(B);
//        c.peakEle(B);
//        int[] C = {1, 100000, 100000};
//        int ans  = c.solvepeak(C);
//        System.out.println(ans);
//        int a = c.factors(1);
//        System.out.println(a);

//        int[] C = { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10 };
//        int d = 10;
//        System.out.println(C[118]);
//        c.findInRange(C,d);

        int[][] m= {{3, 3, 11, 12, 14},
                {16, 17, 30, 34, 35},
                {45, 48, 49, 50, 52},
                {56, 59, 63, 63, 65},
                {67, 71, 72, 73, 79},
                {80, 84, 85, 85, 88},
                {88, 91, 92, 93, 94}};
        System.out.println(c.searchMatrix(m, 94));
//
    }

    private int[] findInRange(int[] A, int B) {

        if(A.length <=1)
            return new int[]{0,0};
        int l=0, r=A.length-1;
        int first=-1, second=-1;

        while(l<=r){
            int mid=l+(r-l)/2;
            System.out.println("mid:"+mid);
            System.out.println((mid==0 || A[mid-1]<B));

            if(A[mid]>B )
                r=mid-1;
            else
                l=mid+1;


            if(A[mid]==B){
                //System.out.println((mid==0 || A[mid-1]<B));
                first = mid;
                System.out.println("first:"+first);

            }

            if(A[mid]==B && (mid==A.length-1 || A[mid+1]>B)){
                second = mid;
            }



        }

        int[] ans = {first, second};
        return ans;
    }

    public int searchMatrix(int[][] A, int B) {
        int n=A.length, m=A[0].length;

        int[] C = new int[n*m];

        int k=0;
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                C[k++] = A[i][j];
            }
        }
        System.out.println(C[C.length-1]);

        int low=0, high=C.length-1;

        while(low <= high){

            int mid = low + (high-low)/2;
            System.out.println("Mid:"+mid+"val:"+C[mid]);

            if(C[mid]==B){
                return 1;
            }

            if(C[mid]<B)
                low = mid+1;
            else
                high = mid-1;
        }

        return 0;
    }

    public double findMedianSortedArrays(final List<Integer> a, final List<Integer> b) {
        int n = a.size();
        int m = b.size();

        int n1 = n < m ? n : m ;

        int l=0, h=n1;

        while(l <= h){
            int midA = l+(h-l)/2;
            int midB = (n+m+1)/2 - midA;


            int max_leftA = (midA==0) ? Integer.MIN_VALUE : a.get(midA-1);
            int min_rightA = (midA==n) ? Integer.MAX_VALUE : a.get(midA);

            int max_leftB = (midB==0) ? Integer.MIN_VALUE : b.get(midB-1);
            int min_rightB = (midB==0) ? Integer.MAX_VALUE : b.get(midB);

            if(max_leftA <= min_rightB && max_leftB <= min_rightA){
                if((n+m) % 2 == 0){
                    return (Integer.max(max_leftA, max_leftB) + Integer.min(min_rightA, min_rightB))/2.0;
                }
                else{
                    return Integer.max(max_leftA, max_leftB);
                }
            }


            if(max_leftA > min_rightB){
                h = midA-1;
            }else{
                l = midA+1;
            }

        }

        return -1;
    }
}
