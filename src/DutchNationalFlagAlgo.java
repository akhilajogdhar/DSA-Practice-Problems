import java.util.HashSet;
import java.util.Set;

public class DutchNationalFlagAlgo {
    public void sort012(int a[], int n)
    {
        // code here

        int i=0, j=0, k=n-1;

        Set<Integer> set = new HashSet<>();
        while(i<=k){
            if(a[i]==0){
                swap(a[i], a[j]);
                i++;
                j++;
            }else if(a[i]==1){
                i++;
            }else{
                //swap(a[i], a[k]);
                int temp = a[i];
                a[i] = a[k];
                a[k]= temp;
                System.out.println("Calling swap");
                k--;
            }
        }
    }

    public void swap(int a, int b){
        int temp = a;
        a = b;
        b = temp;
    }

    public void divisibility(int a, int b, int c, int d){
        int count=0;
        for(int i=1; i<=d; i++){
            if((i%a)==0 ||  (i%b)==0 ||  (i%c)==0 ){
                count++;
            }
        }

        System.out.println(count);
    }

    public static void main(String[] args) {
        DutchNationalFlagAlgo dnf = new DutchNationalFlagAlgo();
        int[] a = {0,2,1,2,0};
//        dnf.sort012(a,5);
//
//        for(int i=0; i<a.length; i++){
//            System.out.println(a[i]);
//        }

        dnf.divisibility(2,3,4, 20);
    }
}
