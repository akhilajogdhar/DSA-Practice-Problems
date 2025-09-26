import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class OverLappingIntervals {

    public ArrayList<Interval> merge(ArrayList<Interval> intervals) {
        ArrayList<Interval> list = new ArrayList<>();

        IntervalsComparator intervalsComparator = new IntervalsComparator();
        Collections.sort(intervals, intervalsComparator);

        int start = intervals.get(0).start;
        int end = intervals.get(0).end;

        for(int i=1; i<intervals.size(); i++){
            if(intervals.get(i).start <= end){
                 start = Math.min(start, intervals.get(i).start);
                 end = Math.max(end, intervals.get(i).end);
            }else{
                list.add(new Interval(start, end));
                start = intervals.get(i).start;
                end = intervals.get(i).end;
            }

        }
        list.add(new Interval(start, end));
        return list;
    }

    public ArrayList<Interval> insert(ArrayList<Interval> intervals, Interval newInterval) {
        ArrayList<Interval> ans = new ArrayList<>();
        for(int i=0; i<intervals.size(); i++){
            Interval curr = intervals.get(i);
            if(newInterval.start > curr.end){
                ans.add(curr);
            }else if(curr.start > newInterval.end){
                ans.add(newInterval);
                for(int j=i; j<intervals.size(); j++){
                    ans.add(intervals.get(j));
                }
                return ans;
            }
            //if overlap
            else{
                newInterval.start = Math.min(newInterval.start, curr.start);
                newInterval.end = Math.max(newInterval.end, curr.end);
            }
        }
        ans.add(newInterval);
        return ans;
    }
    public static int solve(int A) {
        int minHelp=1, i=0;

        while(minHelp<A){
            A=A<<i;
            System.out.println(A);
            i++;
        }

        return minHelp;
    }
//    public static int subArraySum(int[] A) {
//        int ans=0,b=0;
//        for(int i=0; i<A.length; i++){
//            for(int j=i; j<A.length; j++){
//                int subArrSum=0, s=0;
//                for(int k=i; k<=j; k++){
//                    subArrSum = (subArrSum|A[k]);
//                    s= s+A[k];
//                }
//                System.out.println("SubArray sum:"+subArrSum+":"+s);
//                ans = ans|subArrSum;
//                b +=s;
//            }
//        }
//
//        System.out.println(b);
//
//        long div = (10^9+7);
//
//        return Long.valueOf(ans%div).intValue();
//    }


    public static void main(String[] args) {
     //   [ (30, 63), (66, 94), (36, 87), (16, 86), (26, 85), (24, 50), (17, 84), (5, 25), (67, 81),
        //   (23, 54), (84, 99), (48, 85), (23, 28), (3, 86), (63, 79), (18, 73), (6, 68), (34, 40),
        //   (61, 66), (60, 96), (95, 99), (1, 10), (4, 82), (19, 78), (23, 61), (30, 45), (53, 87),
        //   (10, 42), (80, 93), (33, 73), (64, 65), (29, 71), (73, 89), (2, 98), (62, 67), (84, 98),
        //   (43, 58), (20, 45), (86, 92), (22, 100), (72, 74), (5, 52), (48, 56), (69, 93), (8, 98),
        //   (37, 47), (19, 45), (22, 99), (34, 97), (21, 80), (58, 77), (48, 66), (59, 91), (18, 33),
        //   (2, 7), (8, 92), (12, 32), (17, 83), (11, 16), (60, 75), (9, 11), (3, 61), (4, 18), (53, 68),
        //   (17, 39), (18, 93), (15, 55), (4, 34), (48, 85), (61, 65), (59, 77), (15, 37), (62, 82), (4, 78),
        //   (80, 96), (4, 42), (15, 48), (27, 45) ]
        //System.out.println(solve(5));

//        int i=1, ans=0;
//        while(i<4){
//            ans = (ans|i);
//            //System.out.println(ans);
//            i++;
//        }
//        System.out.println(5|2);
        int[] A= {1,2,3,4,5};
        Arrays.sort(A);
       // System.out.println(subArraySum(A));
        int value=0;
        for(int i=0; i<A.length; i++){
            value=value^A[i];
            System.out.println(value);
        }
        System.out.println("val"+value);

        int expValue=0, j=1;
        while(j<=A.length+2){
            expValue=expValue^j;
            j++;
        }

        System.out.println("exp"+expValue);

        int difference = expValue-value;
        System.out.println(difference);

        System.out.println((1|2|3|4));

        int subArrSum=0;
        for(int k=1; k<5; k++){
            subArrSum = (subArrSum|A[k]);
        }
        System.out.println(subArrSum);

    }
}

