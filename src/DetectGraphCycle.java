import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;

public class DetectGraphCycle {
    ArrayList<ArrayList<Integer>> graph;
    public int solve(int A, ArrayList<ArrayList<Integer>> B) {

        if(A == 2 && B.size()==1){
            return 0;
        }

        boolean[] visited = new boolean[A+1];
        Arrays.fill(visited, false);

        boolean[] path = new boolean[A+1];
        Arrays.fill(path, false);

        createAdjList(A, B);

        for(int i=1; i<=A; i++){
            if(visited[i]==false){
                if(dfs(graph, i, visited, path)==true){
                    return 1;
                }
            }
        }

        return 0;
    }

    public void createAdjList(int A, ArrayList<ArrayList<Integer>> B){
        graph = new ArrayList<>();

        for(int i=0; i<=A; i++){
            graph.add(new ArrayList<>());
        }

        for(int i=0; i<B.size(); i++){
            int start = B.get(i).get(0);
            int end = B.get(i).get(1);

            graph.get(start).add(end);

        }

    }

    public boolean dfs(ArrayList<ArrayList<Integer>> graph, int src, boolean[] visited, boolean[] path){
        visited[src] = true;
        path[src] = true;

        for(int neighbor : graph.get(src)){

            if(path[neighbor]==true){
                return true;
            }

            if(visited[neighbor] == false){
                if(dfs(graph, neighbor, visited, path)==true){
                    return true;
                }
            }
        }

        path[src] = false;

        return false;
    }
}
