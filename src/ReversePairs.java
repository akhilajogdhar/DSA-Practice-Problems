public class ReversePairs {
    int mod = 1000000007;

    public int solve(int[] A){
        int low=0, high =A.length-1;

        return mergesort(A, low, high);
    }

    public int mergesort(int[] A, int low, int high){
        if(low>=high)
            return 0;

        int count=0;
        int mid = (low + high)/2;
        int a1 = mergesort(A, low, mid);
        int a2 = mergesort(A, mid+1, high);

        int i=low, j= mid+1;
        while(i<=mid && j <= high){
            if(A[i] > (2*A[j])){
                j++;
                count = (count +(mid-i+1))%mod;
            }else{
                i++;
            }
        }

        merge(A, low, mid, high);
        return (a1+a2+count);
    }

    public void merge(int[] A, int low, int mid, int high){
        int[] C = new int[high-low+1];
        int i= low, j=mid+1, k=0;

        while(i<=mid && j<=high){
            if(A[i]<=A[j]){
                C[k] = A[i++];
            }else{
                C[k] = A[j++];
            }
            k++;
        }

        while(i<=mid){
            C[k++] = A[i++];
        }

        while(j<=high){
            C[k++] = A[j++];
        }

        i = low;
        j =0;

        while(i<=high)
            A[i++] = C[j++];
    }
    public static void main(String[] args) {
        ReversePairs rp = new ReversePairs();

    }
}
