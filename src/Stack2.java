import java.util.*;
import java.util.LinkedList;

public class Stack2 {
    public int largestRectangleArea(ArrayList<Integer> A) {

        if(A.size() == 1){
            return A.get(0);
        }

        int ans=0;

        ArrayList<Integer> nsl = getNearestSmallerIndexLeft(A);

        System.out.println("Nearest smaller index left");
        for(Integer j : nsl){
            System.out.println(j);
        }

        ArrayList<Integer> nrl = getNearestSmallerIndexRight(A);

        System.out.println("Nearest smaller index right");
        for(Integer j : nrl){
            System.out.println(j);
        }

        for(int i=0; i<A.size(); i++){
            ans = Math.max(ans, A.get(i)*(nrl.get(i)-nsl.get(i)-1));
        }

        return ans;

    }

    public ArrayList<Integer> getNearestSmallerIndexLeft(ArrayList<Integer> A){
        Stack<Integer> st = new Stack<>();

        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=0; i<A.size(); i++){
            while(st.size() >0 && A.get(st.peek()) >= A.get(i)){
                st.pop();
            }

            if(st.size()==0){
                ans.add(-1);
            }else{
                ans.add(st.peek());
            }

            st.push(i);
        }

        return ans;

    }

    public ArrayList<Integer> getNearestSmallerIndexRight(ArrayList<Integer> A){

        Stack<Integer> st = new Stack<>();

        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=A.size()-1; i >=0; i--){
            while(st.size()>0 && A.get(st.peek()) >= A.get(i)){
                st.pop();
            }

            if(st.size()==0){
                ans.add(A.size());
            }else{
                ans.add(st.peek());
            }

            st.push(i);
        }

        Collections.reverse(ans);
        return ans;
    }

    public static void main(String[] args) {
        Stack2 stk = new Stack2();
        int[] a = {90,58,69,70,82,100,13,57,47,18};
        ArrayList<Integer> A = new ArrayList<>();
        //Arrays.asList(a);
        A.add(90);
        A.add(58);
        A.add(69);

        A.add(70);
        A.add(82);
        A.add(100);

        A.add(13);
        A.add(57);
        A.add(47);

        A.add(18);


        System.out.println(stk.largestRectangleArea(A));
    }

    public ArrayList<Integer> prevSmaller(ArrayList<Integer> A) {
        Stack<Integer> st = new Stack<>();

        ArrayList<Integer>  ans = new ArrayList<>();

        for(int i=0; i<A.size(); i++){

            //Pop all greater elements
            while(st.size() > 0 && st.peek() >= A.get(i)){
                st.pop();
            }

            //Update ans
            if(st.size() == 0){
                ans.add(-1);
            }else{
                ans.add(st.peek());
            }

            //Push curr ele to stock
            st.push(A.get(i));
        }

        return ans;
    }

    public ArrayList<Integer> nextGreater(ArrayList<Integer> A) {

        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=A.size()-1; i>=0; i--){

            while(st.size() > 0 && st.peek() <= A.get(i)){
                st.pop();
            }

            if(st.size() == 0){
                ans.add(-1);
            }else{
                ans.add(st.peek());
            }

            st.push(A.get(i));
        }

        Collections.reverse(ans);
        return ans;
    }

//    public ArrayList<Integer> getNearestSmallerIndexRight(ArrayList<Integer> A){
//
//        Stack<Integer> st = new Stack<>();
//
//        ArrayList<Integer> ans = new ArrayList<>();
//
//        for(int i=A.size()-1; i >=0; i--){
//            while(st.size()>0 && A.get(st.peek()) >= A.get(i)){
//                st.pop();
//            }
//
//            if(st.size()==0){
//                ans.add(A.size());
//            }else{
//                ans.add(st.peek());
//            }
//
//            st.push(i);
//        }
//
//        Collections.reverse(ans);
//        return ans;
//    }

//    public ArrayList<Integer> getNearestSmallerIndexLeft(ArrayList<Integer> A){
//        Stack<Integer> st = new Stack<>();
//
//        ArrayList<Integer> ans = new ArrayList<>();
//
//        for(int i=0; i<A.size(); i++){
//            while(st.size() > 0 && A.get(st.peek()) >= A.get(i)){
//                st.pop();
//            }
//
//            if(st.size()==0){
//                ans.add(-1);
//            }else{
//                ans.add(st.peek());
//            }
//
//            st.push(i);
//        }
//
//        return ans;
//
//    }

    public String solve(int A) {
        if(A == 1)
            return "11";
        else if(A == 2)
            return "22";

        Queue<String> q = new LinkedList<>();

        q.offer("1");
        q.offer("2");

        int count = 2;
        String ans = new String();

        while(true){
            String num1 = q.poll();
            String first = num1.concat("1");
            String second = num1.concat("2");
            q.offer(first);
            count++;

            if(count == A){
                ans = first.concat(getReverse(first));
                break;
            }

            q.offer(second);
            count++;

            if(count == A){
                ans = second.concat(getReverse(second));
                break;
            }
        }
        return ans;
    }

    public String getReverse(String str){
        StringBuilder s = new StringBuilder(str);
        return s.reverse().toString();
    }

    public ArrayList<Integer> solve324(int A) {

        ArrayList<Integer> ans = new ArrayList<>();

        if(A < 4){
            for(int i=0; i<A; i++){
                ans.add(i+1);
            }
            return ans;
        }


        Queue<Integer> q = new LinkedList<>();

        q.offer(1);
        q.offer(2);
        q.offer(3);

        int count = 3;


        while(true){
            String num1 = Integer.toString(q.poll());
            String first = num1+"1";

            String second = num1+"2";
            String third = num1+"3";

            q.offer(Integer.parseInt(first));
            count++;

            if(count == A){
                ans.add(Integer.valueOf(first+getReverse(first)));
                break;
            }

            q.offer(Integer.parseInt(second));
            count++;

            if(count == A){
                ans.add(Integer.valueOf(second+getReverse(second)));
                break;
            }

            q.offer(Integer.parseInt(third));
            count++;

            if(count == A){
                ans.add(Integer.valueOf(third+getReverse(third)));
                break;
            }
        }
        return ans;
    }

    public int getReverse(int num){
        int revNum=0;
        while(num!=0){
            int rem = num%10;
            num = num/10;
            revNum += rem;
        }
        return revNum;
    }

    public TreeNode buildTree(ArrayList<Integer> A, ArrayList<Integer> B) {
        int index=-1;

        int isi=0, iei=A.size()-1;
        int psi=0, pei=B.size()-1;

        //postorder last ele is root ele
        TreeNode root = new TreeNode(B.get(pei-1));

        //get index of root in inorder
        for(int i=isi; i<= iei; i++){
            if(A.get(i) == root.val){
                index = i;
            }
        }

        //left inorder = isi to index-1
        //right inorder = index+1 to iei

        ArrayList<Integer> C = getSubArray(A, isi, index-1);
        ArrayList<Integer> D = getSubArray(A, index+1, iei);

        //left postorder = psi to psi+(idx-isi)-1
        //right postorder = psi+(idx-isi), pei-1
        ArrayList<Integer> N = getSubArray(A, psi, psi+(index-isi)-1);
        ArrayList<Integer> M = getSubArray(A, psi+(index-isi), pei-1);

        root.left = buildTree(C,N);
        root.right = buildTree(D, M);

        return root;
    }

    public ArrayList<Integer> getSubArray(ArrayList<Integer> A, int si, int ei){
        ArrayList<Integer> ans = new ArrayList<>();
        for(int j=si; j<=ei; j++){
            ans.add(A.get(j));
        }
        return ans;
    }

    public ArrayList<Integer> slidingMaximum12(final List<Integer> A, int B) {
        int max=Integer.MIN_VALUE;
        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=0; i<A.size(); i++){
            max = A.get(i) > max ? A.get(i) : max;
        }

        if(B > A.size()){
            ans.add(max);
            return ans;
        }

        Deque<Integer> dq = new LinkedList<>();
        for(int i=0; i<B; i++){
            //remove smaller elements
            while(dq.size() > 0 && A.get(dq.getLast()) < A.get(i)){
                dq.removeLast();
            }
            //insert current index
            dq.addLast(i);
        }


        ans.add(A.get(dq.getFirst()));

        for(int i=B; i<A.size(); i++){
            //remove smaller elements
            while(dq.size() > 0 && A.get(dq.getLast()) < A.get(i)){
                dq.removeLast();
            }

            //insert current index
            dq.addLast(i);

            //Update the ans
            if(dq.getFirst() <= i-B){
                dq.removeFirst();
            }

            ans.add(A.get(dq.getFirst()));
        }

        return ans;
    }
    int mod = 1000000007;
    public int solve(ArrayList<Integer> A, int B) {
        long sum=0;

        long maxSum = slidingMaximum(A, B);
        long minSum = slidingMinimum(A, B);

        sum = (maxSum+minSum)%mod;

        return (int)sum;
    }

    public long slidingMaximum(final List<Integer> A, int B) {
        long maxSum=0;

        Deque<Integer> dq = new LinkedList<>();
        for(int i=0; i<B; i++){
            //remove smaller elements
            while(dq.size() > 0 && A.get(dq.getLast()) < A.get(i)){
                dq.removeLast();
            }
            //insert current index
            dq.addLast(i);
        }

        maxSum += A.get(dq.getFirst());

        for(int i=B; i<A.size(); i++){
            //remove smaller elements
            while(dq.size() > 0 && A.get(dq.getLast()) < A.get(i)){
                dq.removeLast();
            }

            //insert current index
            dq.addLast(i);

            //Update the ans
            if(dq.getFirst() <= i-B){
                dq.removeFirst();
            }

            maxSum = (maxSum + A.get(dq.getFirst()))%mod;
        }

        return maxSum;
    }

    public long slidingMinimum(final List<Integer> A, int B) {
        long minSum=0;

        Deque<Integer> dq = new LinkedList<>();
        for(int i=0; i<B; i++){
            //remove smaller elements
            while(dq.size() > 0 && A.get(dq.getLast()) > A.get(i)){
                dq.removeLast();
            }
            //insert current index
            dq.addLast(i);
        }

        minSum += A.get(dq.getFirst());

        for(int i=B; i<A.size(); i++){
            //remove smaller elements
            while(dq.size() > 0 && A.get(dq.getLast()) > A.get(i)){
                dq.removeLast();
            }

            //insert current index
            dq.addLast(i);

            //Update the ans
            if(dq.getFirst() >= i-B){
                dq.removeFirst();
            }

            minSum = (minSum + A.get(dq.getFirst()))%mod;
        }

        return minSum;
    }

    public int hasPathSum(TreeNode A, int B) {

        if(A == null)
            return 0;

        if(A.left == null && A.right == null && A.val == 0)
            return 1;

        return hasPathSum(A.left, B-A.val) | hasPathSum(A.right, B-A.val);
    }
}