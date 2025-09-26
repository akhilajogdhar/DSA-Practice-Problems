import java.util.ArrayList;
import java.util.PriorityQueue;

public class MergeNSortedArrays {

    public ListNode mergeKLists(ArrayList<ListNode> a) {

        ListNode root = new ListNode();
        ListNode ans = root;
        PriorityQueue<ListNode> pq = new PriorityQueue<>((b,c)->b.val-c.val);



        for(int i=0; i<a.size(); i++){
            pq.add(a.get(i));
        }

        while(pq.size()>0){
            ListNode removedNode = pq.remove();

            if(removedNode.next != null){
                pq.add(removedNode.next);
            }
            ans.next = removedNode;
            ans = ans.next;
        }

        return root.next;
    }

    public int calculateMinimumHP(int[][] A) {

        int n=A.length;

        int m=A[0].length;

        int[][] dp = new int[n][m];

        for(int i=n-1; i>=0; i--){
            for(int j=m-1; j>=0; j--){

                if(i==n-1 && j==m-1){
                    dp[i][j] = Math.max(1, 1-A[i][j]);
                }
                else if(i==n-1){
                    dp[i][j] = Math.max(1, dp[i][j+1]-A[i][j]);
                }
                else if(j==m-1){
                    dp[i][j] = Math.max(1, dp[i+1][j]-A[i][j]);
                }else{
                    dp[i][j] = Math.max(1, Math.min(dp[i+1][j], dp[i][j+1]-A[i][j]));
                }
            }
        }

        return dp[0][0];
    }

    int mod=1000000007;

    public int solve(int A, int B) {
        int ans=0;
        ArrayList<ArrayList<Integer>> dp = new ArrayList<ArrayList<Integer>>();

        for(int i=1; i<10; i++){
            ans += rec(dp, A-1, B-i);
            ans %= mod;
        }

        return ans;
    }

    public int rec(ArrayList<ArrayList<Integer>> dp, int id, int sum){
        if(sum < 0)
            return 0;

        if((id==0) && (sum==0))
            return 1;

        if(id==0)
            return 0;

        if(dp.get(id).get(sum) != 1){
            return dp.get(id).get(sum);
        }

        int ans=0;

        for(int i=0; i<10; i++){
            ans += rec(dp, id-1, sum-i);
            ans %= mod;
        }

        dp.add(new ArrayList<Integer>());
        dp.get(id).add(ans);

        return ans;
    }
}

