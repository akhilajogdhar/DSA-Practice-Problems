public class ExamPractice {

    public int minimumPerfectSquare(int A){
        int[] dp = new int[A+1];

        dp[0] = 0;
        dp[1] = 1;

        for(int i=2; i<=A; i++){
            int ans = Integer.MAX_VALUE;

            for(int x=1; x*x <= i; x++){
                ans = Math.min(ans, dp[i-x*x]);
            }

            dp[i] = ans+1;

        }

        return dp[A];
    }
}
