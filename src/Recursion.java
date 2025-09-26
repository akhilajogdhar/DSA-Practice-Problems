import java.util.ArrayList;

public class Recursion {
    public ArrayList<ArrayList<Integer>> towerOfHanoi(int A) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        if(A==0)
            return ans;
        else
            return  toh(A,  ans, 1, 2, 3);
    }

    public ArrayList<ArrayList<Integer>> toh(int n, ArrayList<ArrayList<Integer>> ans, int src, int helper, int dest){
        ArrayList<Integer> temp = new ArrayList<>();
        toh(n-1, ans, src, dest, helper);
        temp.add(n); temp.add(src); temp.add(dest);
        ans.add(temp);
        return toh(n-1, ans, helper, src, dest);
    }

    public static int pow(int A, int B, int C) {
        if(A==0)
            return 0;

        if(B==0)
            return 1;

        long ans = pow(A,B/2, C)%C;

        ans = (ans*ans)%C;

        if(B%2==1)
            ans = (A*ans)%C;

        //for negative cases
        ans = (ans+C)%C;
        System.out.println(ans);
        return (int)ans;
    }
}
