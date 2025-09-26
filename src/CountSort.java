import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CountSort {
    public void sort(int[] A){
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for(int i=0; i<A.length; i++){
            max = A[i] > max ? A[i] : max;
            min = A[i] < min ? A[i] : min;
        }

        int[] freq = new int[max-min+1];

        for(int i=0; i<A.length; i++){
            freq[A[i]-min]++;
        }

        int k=0;

        for(int i=0; i<freq.length; i++){
            int val = i+min;
            for(int j=1; j<=freq[i]; j++){
                A[k++] = val;
            }
        }
    }

    public int searchInsert(int[] A, int B){
        int low=0, high= A.length-1;
        if(A[high]<B)
            return A.length;

        while(low<high){
            int mid = low + (high-low)/2;

            if(A[mid]==B)
                return mid;

            if(A[mid]>B)
                high = mid-1;
            else
                low = mid +1;
        }

        return low;
    }

    public ArrayList<Integer> searchRange(final List<Integer> A, int B) {
        System.out.println("size:"+A.size());
        System.out.println(A.get(67));

        ArrayList<Integer> list= new ArrayList<>();
        if(A.size() <=1){
            list.add(0);
            list.add(0);
            return list;
        }

        int left = findFirstOccurence(A, B);
        System.out.println("left:"+left);
        int right = findLastOccurence(A, B);

        System.out.println("right:"+right);


        list.add(left);
        list.add(right);

        return list;
    }

    public int findFirstOccurence(List<Integer> A, int B){
        int first=-1, low=0, high=A.size()-1;

        while(low<=high){
            int mid = low+(high-low)/2;

            System.out.println("mid:"+mid);
            if(A.get(mid)==B){
                System.out.println("selected:"+mid);
            }
            if(A.get(mid)==B && (mid==0 || A.get(mid-1)<B )){
                    //(mid==0 || A[mid-1]<B)
                return mid;
            }
            else if(A.get(mid)>B) {
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }

        return first;
    }

    public int findLastOccurence(List<Integer> A, int B){
        int last=-1, low=0, high = A.size()-1;

        while(low<=high){
            int mid = low+(high-low)/2;

            if(A.get(mid)==B && (mid==A.size()-1 || A.get(mid+1)>B)){
                //System.out.println(mid);
                return mid;
            }

            else if(A.get(mid)>B)
                high = mid-1;
            else
                low = mid+1;
        }

        return last;
    }

    public int findPeak(int[] A){
        int peak=-1;

        int low=0, high= A.length-1;

        while(low<=high){
            int mid = low + (high-low)/2;

            if((mid==0 || A[mid-1]<=A[mid]) && (mid==A.length-1 || A[mid+1]<=A[mid])){
                return A[mid];
            }

            if(mid==0 || A[mid-1]<A[mid])
                low = mid+1;
            else
                high = mid-1;
        }
        return peak;
    }


    public double findMedianSortedArrays(final List<Integer> a, final List<Integer> b) {
        int n = a.size();
        int m = b.size();

        if(m>n)
            return findMedianSortedArrays(b,a);

        int l=0, r=n;

        while(l <= r){
            int mid = l+(r-l)/2;
            int x = (n+m+1)/2;

            int cut1 = mid;
            int cut2 = x- mid;

            int l1 = cut1 >= 1? a.get(cut1-1) : Integer.MIN_VALUE;
            int r1 = cut1 < n ? a.get(cut1) : Integer.MAX_VALUE;

            int l2 = cut2 >= 1 ? b.get(cut2-1) : Integer.MIN_VALUE;
            int r2 = cut2 < m ? b.get(cut2) : Integer.MAX_VALUE;

            if((l1 <= r2) && (l2 <= r1)){
                if((n+m)%2==0){
                    return (Math.max(l1,l2)+Math.min(r1,r2))/2;
                }else{
                    Math.max(l1,l2);
                }
            }else if(l1 > r2){
                r = mid-1;
            }else{
                l = mid+1;
            }
        }

        return -1;
    }
    public static void main(String[] args) {
        CountSort cs = new CountSort();
        ArrayList<Integer> A = new ArrayList<>(Arrays.asList( 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10));
        cs.searchRange(A, 10);
    }
}
