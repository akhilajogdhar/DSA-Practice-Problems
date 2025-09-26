import java.util.ArrayList;
import java.util.Map;

public class Array2D {
    public static int solve(ArrayList<ArrayList<Integer>> A, int B) {
//        int i=0, j=A.get(0).size()-1;
//        System.out.println(i+":"+j);
//
//        while(i<A.size() && j>=0){
//            System.out.println(A.get(i).get(j));
//            if(A.get(i).get(j)==B)
//                return ((i+1)*1009+(j+1));
//            else if(A.get(i).get(j)>B)
//                j--;
//            else if(A.get(i).get(j) <B)
//                i++;
//        }

        int i=0, j=A.get(0).size()-1;
        int ans = Integer.MAX_VALUE;

        while(i<A.size() && j>=0){
            System.out.println(i+":"+j);
            System.out.println(A.get(i).get(j));
            if(A.get(i).get(j)==B){
                ans = ans > ((i+1)*1009+(j+1)) ? ((i+1)*1009+(j+1)) : ans;
                System.out.println(ans);
                i--;
                //return ((i+1)*1009+(j+1));
            }

            else if(A.get(i).get(j)>B){
                System.out.println("decresing j");
                j--;
            }

            else if(A.get(i).get(j) < B){
                i++;
                System.out.println("increasing i");
            }

        }

        if(ans == Integer.MAX_VALUE)
            return -1;
        else
            return ans;
    }

    public static int rowWithMaxOnes(int[][] A) {
        int row=0;
        int i=0, j= A[0].length-1;

        while(i<A.length && j>=0){
            System.out.println("i"+i+":j"+j);
            while(A[i][j]==1 && j>0){
                System.out.println("j value:"+j);
                j--;
                row=i;
            }
            i++;
        }
        return row;
    }

    public int[] flip(String A) {
        int sum=0, maxSum = Integer.MIN_VALUE;
        
        int[] ans = new int[2];
        int left=0, right=0;
        for(int i=0; i<A.length(); i++){
            if(A.charAt(i)=='1')
                sum += -1;
            else 
                sum += 0;
            
            if(sum>maxSum){
                maxSum = sum;
                ans[0] = left+1;
                ans[1] = right+1;
            } else if (sum<0) {
                sum = 0;
                left = i + 1;
                right = i + 1;
            }else{
                right = right+1;
            }
        }

        if(maxSum == 0)
            return new int[0];
        else
            return ans;
    }

    public static int findMissingNum(int[] A){
        for(int i=0; i<A.length; i++){
            if(A[i]<=0)
                A[i] = A.length+3;
        }

        for(int i=0; i<A.length; i++){
            int ele = Math.abs(A[i]);
            System.out.println(ele);
            int index = ele-1;
            System.out.println("index:"+index);
            if(index<A.length)
                A[index] = -1* Math.abs(A[index]);
        }

        for(int i=0; i<A.length; i++){
            if(A[i]>0){
                System.out.println(i+1);
                return i+1;
            }

        }
        System.out.println(A.length+1);

        return A.length+1;
    }

    public static int minSwaps(int[] A, int B) {
        int window_size=0;
        for(int i=0; i<A.length; i++){
            if(A[i] <= B)
                window_size++;
        }

        System.out.println("window_size:"+window_size);

        if(window_size==1 || window_size==0 || window_size==A.length)
            return 0;

        int largerEleInWindow=0;
        int minSwaps = Integer.MAX_VALUE;
        for(int i=0;i<window_size; i++){
            if(A[i] > B)
                largerEleInWindow++;
        }
        System.out.println("Larger ele in 1st window:"+largerEleInWindow);

        if(largerEleInWindow < minSwaps)
            minSwaps = largerEleInWindow;

        int st=1, end=window_size;

        while(end < A.length){
            if(A[st-1]>B)
                largerEleInWindow--;

            if(A[end] > B)
                largerEleInWindow++;

            if(largerEleInWindow < minSwaps)
                minSwaps = largerEleInWindow;

            System.out.println("Start:"+st+" End:"+end+ " MinSwaps:"+minSwaps);
            st++;
            end++;
            System.out.println(minSwaps);

        }

        System.out.println("End"+end);
        System.out.println(A.length);

        return minSwaps;

    }
    public static void main(String[] args) {
//        ArrayList<Integer> list = new ArrayList<>();
//        ArrayList<ArrayList<Integer>> A = new ArrayList<>();
//        list.add(1);
//        list.add(2);
//        //list.add(3);
//        A.add(list);
//        list = new ArrayList<>();
//
//        list.add(3);
//        list.add(3);
//        //list.add(6);
//        A.add(list);
////        list = new ArrayList<>();
////
////        list.add(7);
////        list.add(8);
////        list.add(9);
////        A.add(list);
//        //list = new ArrayList<>();
//        System.out.println(solve(A,3));
//        int[][] A = {{0,0,1,1},{0,0,1,1},{0,0,1,1},{1,1,1,1}};
//        System.out.println(rowWithMaxOnes(A));

//        int[] A = {52,7,93,47,68,26,51,44,5,41,88,19,78,38,17,13,24,74,92,5,84,27,48,49,37,59,3,56,79,26,55,60,16,83,63,40,55,9,96,29,7,22,27,74,78,38,11,65,29,52,36,21,94,46,52,47,87,33,87,70};
//        System.out.println(A[59]);
//        System.out.println(minSwaps(A,19));

        int[] A = {1};
        System.out.println(findMissingNum(A));



    }
}
