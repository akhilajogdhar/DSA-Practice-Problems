public class mergeSort {

    public static void sort(int[] arr, int l, int r){
        if(l<r){
           int  mid = l+(r-l)/2;

            //System.out.println(mid);
           sort(arr, l, mid);
           sort(arr, mid+1, r);
           merge(arr, l, mid,r);

        }


    }

    public static void merge(int[] arr, int left, int mid, int right ){
        int a1=mid-left+1;
        int a2 = right-mid;

        //System.out.println(a1+":"+a2);

        int[] temp1 = new int[mid-left+1];
        int[] temp2 = new int[right-mid];

        //copying to temporary arrays
        for(int i =0;i<a1;i++)
            temp1[i]=arr[left+i];
        for(int j=0;j<a2;j++)
            temp2[j]=arr[mid+1+j];

        int k=0, l=0,m=0;
        while(k<a1 && l<a2){
            if(temp1[k]<temp2[l]){
                arr[m]= temp1[k];
                m++;
                k++;
            }else{
                arr[m]= temp2[l];
                l++;
                m++;
            }
        }

        //copying remaining values
        while(k<a1){
            arr[m]= temp1[k];
            m++;
            k++;
        }

        while(l<a2){
            arr[m]= temp1[l];
            m++;
            l++;
        }
    }
    public static void main(String[] args) {
        // Press Alt+Enter with your caret at the highlighted text to see how
        // IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");
        int[] nums = {200, 100, 4, 2,3,1};
        int left = 0;
        int right = nums.length-1;
        //System.out.println(left+":"+right);
        sort(nums, left, right);

    }

}
