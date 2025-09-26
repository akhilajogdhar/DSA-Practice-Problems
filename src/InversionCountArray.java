public class InversionCountArray {

    int count=0, mod= 1000000007;
    public int getInversionCount(int[] A){
        int low=0, high = A.length-1;
        mergeSort(A, low, high);
        return count;
    }

    public void mergeSort(int[] A, int low, int high){
        if(low>=high)
            return;
        int mid = low+ (high-low)/2;
        mergeSort(A, low, mid);
        mergeSort(A, mid+1, high);
        merge(A, low, mid, high);

    }

    public int merge(int[] A, int low, int mid, int high){
        int[] C = new int[mid-low+1];
        for(int i=low; i<=mid; i++){
            C[i-low] = A[i];
        }

        int[] B = new int[high-mid];
        for(int i=mid+1; i<=high; i++){
            B[i-mid-1] = A[i];
        }

        int n=C.length, m=B.length;

        int i=0, j=0, k=low;
        while(i<n && j<m){
            if(C[i]<=B[j]){
                A[k] = C[i];
                i++;
            }else{
                A[k] = B[j];
                j++;
                count =(count + (n-i))%mod;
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


    public static void main(String[] args) {
        InversionCountArray ia = new InversionCountArray();
    }
}
