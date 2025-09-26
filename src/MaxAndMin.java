import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;

public class MaxAndMin {
    public int solve(ArrayList<Integer> A) {

        //long maxSum=0, minSum=0;
        int mod = 1000000007;
        long ans=0;

        ArrayList<Integer> ngl  = getNearestGreaterIndexLeft(A);
        ArrayList<Integer> ngr  = getNearestGreaterIndexRight(A);

        ArrayList<Integer> nsl  = getNearestSmallerIndexLeft(A);
        ArrayList<Integer> nsr  = getNearestSmallerIndexRight(A);


        for(int i=0; i<A.size(); i++){

            long i_max = (long)(i-ngl.get(i)) * (ngr.get(i)-i);
            long i_min = (long)(i-nsl.get(i)) * (nsr.get(i)-i);

            ans += (i_max-i_min)* (long)A.get(i);
        }

        return (int) ans%mod;
    }

    public ArrayList<Integer> getNearestGreaterIndexRight(ArrayList<Integer> A) {

        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=A.size()-1; i>=0; i--){

            while(st.size() > 0 && A.get(st.peek()) < A.get(i)){
                st.pop();
            }

            if(st.size() == 0){
                ans.add(A.size());
            }else{
                ans.add(st.peek());
            }

            st.push(i);
        }

        Collections.reverse(ans);
        return ans;
    }

    public ArrayList<Integer> getNearestGreaterIndexLeft(ArrayList<Integer> A) {

        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=0; i<A.size(); i++){

            while(st.size() > 0 && A.get(st.peek()) <= A.get(i)){
                st.pop();
            }

            if(st.size() == 0){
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
            while(st.size()>0 && A.get(st.peek()) > A.get(i)){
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

    public ArrayList<Integer> getNearestSmallerIndexLeft(ArrayList<Integer> A){
        Stack<Integer> st = new Stack<>();

        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=0; i<A.size(); i++){
            while(st.size() > 0 && A.get(st.peek()) >= A.get(i)){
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

    public static void main(String[] args) {
        MaxAndMin mn = new MaxAndMin();
        ArrayList<Integer> A = new ArrayList<>();
        //992387,932142,971117,934674,988917,967890,948508,970347
        A.add(992387);
        A.add(932142);
        A.add(971117);

        A.add(934674);
        A.add(988917);
        A.add(967890);

        A.add(948508);
        A.add(970347);

        mn.solve(A);
    }
}
