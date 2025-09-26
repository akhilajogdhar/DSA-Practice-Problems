import java.util.ArrayList;
import java.util.List;

class UnvisitedLeaves {
    public int solution(int N, int leaves, int frogs[]) {
        boolean visited[] = new boolean[N] ;
        int[] out=new int[N+1];
        System.out.println(out.length);
        int unvisited = leaves;
        for(int i=0;i<N;i++){
            int fr = frogs[i];

            //if num =1 then all are visited
            if(fr == 1)
                return 0;

            //leaves=4 & fr=7 then it can't visit
            if(fr > leaves)
                continue;

            //if already visited
            if(visited[fr] == true)
                continue;

            for(int j = fr;j<=leaves; j=j+fr){
                if(visited[j]== false)
                    unvisited--;
                visited[j] =true;

            }

        }
        return unvisited;
    }
}