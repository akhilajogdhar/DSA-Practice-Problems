import java.util.Arrays;

public class TargetSum {
    int[] A ={};
    int target=60;
    int n=A.length;
    int[][] dp = new int[n][target+1];


   //fill dp with -1
    public int solve(int target, int[] A, int[][] dp, int i){


        if(target==0)
            return 1;

        if(target<0 || i<0){
            return 0;
        }

        if(dp[i][target] != -1 ){
            return dp[i][target];
        }

        int f1 = solve(target, A, dp, i-1); //dp[i-1][target];
        int f2 = solve(target-A[i], A, dp, i-1);

        dp[i][target] = Integer.max(f1, f2);
        return dp[i][target];
    }
}
