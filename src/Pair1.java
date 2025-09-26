public class Pair1 implements Comparable<Pair1>{
    public int value;
    public int listIndex;
    public int dataIndex;

    public Pair1(int v, int li, int di){
        this.value = v;
        this.listIndex = li;
        this.dataIndex = di;
    }

    @Override
    public int compareTo(Pair1 o) {
        return this.value-o.value;
    }
}
