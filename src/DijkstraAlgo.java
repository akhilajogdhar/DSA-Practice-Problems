import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class DijkstraAlgo {
    ArrayList<ArrayList<Pair>> graph;
    public int[] solve(int A, int[][] B, int C) {

        int[] distance = new int[A];
        Arrays.fill(distance, Integer.MAX_VALUE);

        createAdjList(B, A);

        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.add(new Pair(C,0));

        distance[C]=0;

        while(pq.size() != 0){
            Pair rp = pq.poll();


            if (rp.weightSoFar > distance[rp.destination]) {
                continue;
            }


            distance[rp.destination] = rp.weightSoFar;

            for (Pair o : graph.get(rp.destination)) {

                //calculate new weight
                int newDist = rp.weightSoFar + o.weightSoFar;

                //if new weight is lesser than updated weight, the update new weight in distance array
                //and new weight & destination in queue
                if (newDist < distance[o.destination]) {
                    distance[o.destination] = newDist;
                    pq.add(new Pair(o.destination, newDist));
                }
            }
        }

        //check if any node is unvisited
        for(int i=0; i<distance.length; i++){
            if(distance[i]==Integer.MAX_VALUE){
                distance[i] = -1;
            }
        }

        return distance;
    }

    public void createAdjList(int[][] B, int A){
        this.graph = new ArrayList<>();

        for(int i=0; i<A; i++){
            this.graph.add(new ArrayList<>());
        }

        for(int i=0; i<B.length; i++){
            int start = B[i][0];
            int end = B[i][1];
            int weight = B[i][2];

            this.graph.get(start).add(new Pair(end, weight));
            this.graph.get(end).add(new Pair(start, weight));
        }

    }

}
class Pair implements Comparable<Pair>{
    int destination;
    int weightSoFar;

    public Pair(int d, int w){
        this.destination = d;
        this.weightSoFar = w;
    }

    @Override
    public int compareTo(Pair o) {
        return this.weightSoFar-o.weightSoFar;
    }
}
