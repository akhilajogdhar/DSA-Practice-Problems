public class IslandsCount {
    public int solve(int[][] A) {
        int count=0;

        for(int i=0; i<A.length; i++){
            for(int j=0; j<A[0].length; j++){
                if(A[i][j]==1){
                    count++;
                    dfs(A, i, j);
                }
            }
        }
        return count;
    }

    public void dfs(int[][] A, int i, int j){
        A[i][j] = 2;

        int n = A.length, m=A[0].length;

        int[] x_direc = {-1, 0, 1, 0};
        int[] y_direc = {0, -1, 0, 1};

        for(int k=0; k<4; k++){
            int ni = i + x_direc[k];
            int nj = j + y_direc[k];

            if(ni >=0 && ni< n && nj>=0 && nj<m && A[ni][nj] == 1){
                dfs(A, ni, nj);
            }
        }

    }

    public static void main(String[] args) {
        int[][] A= {{0,0,1,0,1,0,1,1,1},{0,1,0,0,1,1,1,0,1}};
        IslandsCount is = new IslandsCount();
        is.solve(A);
    }
}
