import java.util.HashMap;

public class Test1 {

    public int solve(int[] A){
        int alpha=0, beta=0;

        int i=0, n=A.length;
        while(i<=n-2){
            if(A[i] == 1 && A[i] != A[i+1]){
                alpha++;

                if(A[i]==i+1){
                    beta++;
                }
            }
            if(A[i] == A[i+1]){
                int index= i;
                int count=1;
                while(i != n-1 && A[i] == A[i+1]){
                    count++;
                    i++;
                }
                //System.out.println("Count:"+A[index]+":"+count);
                if(count==A[index]){
                    alpha++;
                }
                if(A[index]==index+1){
                    beta++;
                }

                //System.out.println("Alpha:"+alpha);
                //System.out.println("Beta:"+beta);
            }else{
                i++;
            }
        }

        System.out.println(alpha);
        System.out.println(beta);
        return alpha-beta;
    }

    public static void main(String[] args) {
        Test1 t = new Test1();
        //int[] A = {4,2,2,3,3,3,1,5,5,5,5,5,2,2};
        int[] A = {1,2,3,4,5};
        System.out.println(t.solve(A));
    }
}
