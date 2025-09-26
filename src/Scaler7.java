import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;

public class Scaler7 {

    public static ArrayList<Integer> getColumnSum(ArrayList<ArrayList<Integer>> A){
        ArrayList<Integer> list = new ArrayList<>();
        int row= A.size();
        int col= A.get(0).size();
        for(int i=0;i<col;i++){
            int sum=0;
            for(int j=0;j<row;j++){
                sum += A.get(i).get(j);
            }
            list.add(sum);
        }
        return list;
    }

    public static ArrayList<ArrayList<Integer>> diagonal(ArrayList<ArrayList<Integer>> A) {

        int  N=A.size();
        ArrayList<ArrayList<Integer>> output = new ArrayList<>();

        ArrayList<Integer> list = new ArrayList<>();
        for(int c=0;c<N;c++){
            int i=0, j=c;
            while(i<N && j>=0){
                list.add(A.get(i).get(j));
                i++;
                j--;
            }

        }

        for(int r=1;r<N;r++){
            int i=r, j=N-1;
            while(i<N && j>=0){
                list.add(A.get(i).get(j));
                i++;
                j--;
            }
        }
        return output;
    }

    public static int[][] solve(int[][] A) {

        int row = A.length;
        int col = A[0].length;
        System.out.println("Row:"+row+" Column:"+col);
        int output[][] = new int[col][row];
        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                output[j][i] = A[i][j];
//                System.out.println("Ele:"+A[j][i] +" Row:"+j+ " Col:"+i+" To be swapped with:"+A[i][j]);
//                //System.out.println("Ele:"+A[i][i] +" Row:"+j+ " Col:"+i);
//                A[i][j] = A[j][i];
//                A[j][i] = temp;
            }
        }

        for(int i=0;i<output.length;i++) {
            for (int j = 0; j < output[0].length; j++) {
                System.out.println(output[i][j]);
            }
        }
        return A;
    }

    public static int minorDiagonalSum(final int[][] A) {
        int sum=0;
        for(int i=0;i<A.length;i++){
            for(int j=0;j<A[0].length;j++){
                int a=i+1, b=j+1;
                if(a+b == A.length+1){
                    sum += A[i][j];
                }
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();

//        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
//        ArrayList<Integer> A = new ArrayList<>();
////        A.add(4);
////        A.add(3);
////        A.add(2);
////        A.add(5);
////        A.add(6);
//        A.add(1);
//        A.add(2);
//        A.add(3);
//        A.add(4);
//        list.add(A);
//        ArrayList<Integer> B = new ArrayList<>();
//        B.add(5);
//        B.add(6);
//        B.add(7);
//        B.add(8);
//        list.add(B);
//        int C[][] = { {21,62,16,44,55,100,16,86,29},
//                      {62,72,85,35,14,1,89,15,73},
//                      {42,44,30,56,25,52,61,23,54},
//                      {5,35,12,35,55,74,50,50,80},
//                      {2,65,65,82,26,36,66,60,1},
//                      {18,1,16,91,42,11,72,97,35},
//                      {23,57,9,28,13,44,40,47,98}};
        int D[][] = {{47,-59,20,33,20,-47,-87,-59,85},
                    {8,-67,48,-10,-23,-68,-28,62,-94},
                    {-50,77,-39,-57,15,71,44,13,-53},
                    {-30,43,-92,-94,42,37,95,7,19},
                    {-1,92,-85,20,-53,-16,31,-95,4},
                    {-62,49,0,53,-93,-61,-49,86,97},
                    {62,-26,-1,-38,59,-93,-93,12,-90},
                    {78,85,90,89,-65,5,48,40,-86},
                    {-79,-68,-89,90,-40,47,68,-25,92}};
        int row= D.length;
        int col= D[0].length;
        System.out.println("Row:"+row);
        System.out.println("Column:"+col);
        //System.out.println(minorDiagonalSum(D));
        int[] a = {10,20,30};
        int[] b = {20};
        //Integer[] arr = Arrays.stream(b).boxed().toArray(Integer[]::new);
//        Collections.sort(a, Collections.reverseOrder());
//        Collections.sort(a, Collections.reverseOrder());
        //Arrays.sort(a, Collections.reverseOrder());
        int len = a.length;
        System.out.println(a.length);
        //change(a);
        //swap(a,b);
        System.out.println(a[0]+"  "+b[0]);


    }

    static void swap(int []a, int[] b){
        int temp = a[0];
        a[0] = b[0];
        b[0] = temp;
    }

    private static void change(int[] i) {
        i = new int[2];
        i[0] = 50;
    }
}
