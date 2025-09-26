public class Pair2 implements Comparable<Pair2>{
    int expiryTime;
    int profit;

    public Pair2(int eTime, int profit){
        this.expiryTime = eTime;
        this.profit = profit;
    }


    @Override
    public int compareTo(Pair2 o) {
        return this.expiryTime-o.expiryTime;
    }
}
