import java.util.Comparator;

public class IntervalsComparator implements Comparator<Interval> {
    @Override
    public int compare(Interval i1, Interval i2) {
        return Integer.compare(i1.start, i2.start);
    }
}
