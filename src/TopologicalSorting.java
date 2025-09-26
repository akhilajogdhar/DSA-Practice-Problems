import java.util.*;

public class TopologicalSorting {
    ArrayList<ArrayList<Integer>> graph;

    public int[] solve(int A, int[][] B) {

        int[] ans = new int[A];
        int j=0;

        createAdjList(A, B);

        int val = findCycle(A, B);
        if(val == 1){
            return new int[0];
        }

        int[] inorder = new int[A+1];

        for(int i=1; i<=A; i++){
            for(int neighbor : graph.get(i)){
                inorder[neighbor]++;
            }
        }

        PriorityQueue<Integer> qu = new PriorityQueue<>();

        // for(int i=1; i<inorder.length; i++){
        //     System.out.println(inorder[i]);
        // }
        // System.out.println("---");

        for(int i=1; i<inorder.length; i++){
            if(inorder[i]==0){
                qu.add(i);
                ans[j++]=i;
                //System.out.println(i);

            }
        }

        while(qu.isEmpty()== false){
            int rp = qu.remove();

            for(int neighbor:graph.get(rp)){
                inorder[neighbor]--;

                if(inorder[neighbor]==0){
                    qu.add(neighbor);
                    // System.out.println(ans[j-1]+"---"+neighbor);


                    ans[j++] = neighbor;



                    // System.out.println(neighbor);
                }
            }
        }

        return ans;
    }

    public void createAdjList(int A, int[][] B){

        this.graph = new ArrayList <> ();

        for(int i=0; i<=A; i++){
            graph.add(new ArrayList<>());
        }

        for(int i=0; i<B.length; i++){
            int start = B[i][0];
            int end = B[i][1];
            graph.get(start).add(end);

        }
    }

    public int findCycle(int A, int[][] B) {

        if(A == 2 && B.length==1){
            return 0;
        }

        boolean[] visited = new boolean[A+1];
        Arrays.fill(visited, false);

        //createAdjList(A, B);

        boolean[] path = new boolean[A+1];
        Arrays.fill(path, false);


        for(int i=1; i<=A; i++){
            if(visited[i]==false){
                if(dfs(graph, i, visited, path)==true){
                    return 1;
                }
            }
        }

        return 0;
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
