import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class TwoPointers {

    public int solve(int[] A, int B) {
        int left = 0, right = A.length-1;

        long count=0;
        int mod = 1000000007;


        while(left<A.length && right>=0){
            System.out.println(A[left]+":"+A[right]);
            long area = A[left]*A[right];
            System.out.println("area:"+area);
            if(area < B){

                count += (right+1);
                System.out.println("area:"+area+"count:"+count+"right:"+right);
                left++;
            }else{
                right--;
            }
        }
        int ans = (int)count%mod;
        System.out.println(ans);

        return (int) ans;
    }

    public int threeSumClosest(int[] A, int B) {

        int n=A.length;
        if(n < 3)
            return -1;

        Arrays.sort(A);

//        //int i=0, j=i+1, k=n-1;
//        if(B<0)
//            B= (-1*B);
        int currSum = Integer.MAX_VALUE;
        int sum=0, count=0;

        for(int i=0; i<n-2; i++){
            int a=i;
            int b = i+1;
            int c = n-1;

            while(b<c){
                sum = A[a]+A[b]+A[c];

                if(Math.abs(sum-B) < Math.abs(currSum-B)){

                    System.out.println("sum-b:"+Math.abs(sum-B));
                    System.out.println("currsum-B:"+Math.abs(currSum-B));
                    currSum = B;
                }
                if(sum >B){
                    c--;
                }
                if(sum < B){
                    b++;
                }
                if(sum==B){
                    return B;
                }
            }
        }

        System.out.println(currSum);
        return currSum-1;
    }

    public static boolean isFrequencyUnique(int n, int[] arr) {
        // code here

        Map<Integer, Integer> map = new HashMap<Integer, Integer>();

        for(int i=0; i<n; i++){
            int val = map.getOrDefault(arr[i],0);

            if(map.containsValue(val)){
                return false;
            }

            map.put(arr[i], map.getOrDefault(arr[i],0));
        }

        return true;
    }

    public int[] maxone(int[] A, int B) {

        int ans=0, n=A.length, zeros_Count=0;

        int j=0, l=0, r=0;

        for(int i=0; i<n; i++){

            if(A[i]==1){
                System.out.println("i:"+i+":j:"+j);
                ans = Math.max(ans, i-j+1);

               // l = j;
               // r = i;
            }else{

                zeros_Count++;

                if(zeros_Count <= B){
                    ans = Math.max(ans, i-j+1);
                    l = j;
                    r = i;
                }else{

                    while(A[j] != 0){
                        j++;
                    }
                    j++;
                    zeros_Count = B;
                }
            }
        }

        System.out.println(l+":"+r);
        System.out.println(ans);

        int[] out = new int[r-l+1];
        int k=0;
        while(l<=r){
            out[k++] = l;
            l++;
        }


        return out;
    }

    public static void main(String[] args) {
        TwoPointers tp = new TwoPointers();
//        int[] A = {1,2,3,4,5};
//        //tp.solve(A, 5);
//        //int[] B = {-10,-10, -10};
//        //tp.threeSumClosest(B, -5);
//        int[] C = {1, 1, 0, 1, 1, 0, 0, 1, 1, 1};
//        tp.maxone(C, 1);

        tp.infiToPost("v/(i-p)+p/(m^u/v)^r/(e+x*s)^f*(j^u)+y-(l*m*t)");
    }

    public int solve(String A) {

        Stack<Character> st = new Stack<>();

        for(int i=0; i<A.length(); i++){
            char ch = A.charAt(i);

            if(ch == '(' || ch == '[' || ch == '{') {
                st.push(ch);
            }else{
                if(st.isEmpty() == true) {
                    return 0;
                }
                else if((ch == ')' && st.peek() != '(') || (ch == '}' && st.peek() != '{') || (ch == ']' && st.peek() != '[')){
                    return 0;
                }
                else{
                    st.pop();
                }
            }
        }

        if(st.isEmpty() == false)
            return 0;
        else
            return 1;
    }

    public String doubleChar(String A) {
        Stack<Character> st = new Stack<>();

        for(int i=0; i<A.length(); i++){
            char ch = A.charAt(i);
            if(st.isEmpty()){
                st.push(ch);
            }else if(st.peek() == ch){
                st.pop();
            }else{
                st.push(ch);
            }
        }

        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }


    public int evalRPN(String[] A) {
        Stack<Integer> st = new Stack<>();

        for(int i=0; i<A.length; i++){
            String str = A[i];

            if(str.equals("+") || str.equals("-") || str.equals("*") || str.equals("/")){
                int op1 = st.pop();
                int op2 = st.pop();
                int res = evaluate(op1, op2, str);
            }else{
                st.push(Integer.valueOf(str));
            }
        }

        return st.pop();
    }

    public int evaluate(int op1, int op2, String str){
        if(str.equals("+")){
            return op1+op2;
        }else if(str.equals("-")){
            return op1-op2;
        }else if(str.equals("*")){
            return op1*op2;
        }else{
            return op1/op2;
        }
    }

    //(a+(a+b))
    public int braces(String A) {
        Stack<Character> st = new Stack<>();

        for(int i=0; i<A.length(); i++){
            char ch = A.charAt(i);

            if(ch == '(' || ch == '+' || ch == '-' || ch == '*' || ch == '/'){
                System.out.println("pushing:"+ch);
                st.push(ch);
            }else if(ch >= 97 && ch <= 122){
                System.out.println("alpha");
            }else{
                char op = st.pop();
                System.out.println("opr:"+op);
                if(op == '+'|| op == '-' || op == '*' || op == '/'){
                    st.pop();
                }
            }
        }

        if(!st.isEmpty())
            return 1;
        else
            return 0;
    }

    public String infiToPost(String A) {
        Stack<Character> st = new Stack<>();

        StringBuilder sb = new StringBuilder();
        int top=0;

        //a*(r+o*h) //aroh*+*
        for(int i=0; i<A.length(); i++){
            char ch = A.charAt(i);

            if(ch >= 97 && ch <= 122 ){
                sb.append(ch);
                System.out.println(sb.toString());
            }else if(ch=='('){
                st.push(ch);
            }else if(ch == ')'){
                while(st.peek() != '('){
                    sb.append(st.peek());
                    System.out.println(st.peek());
                    st.pop();
                }
                st.pop(); // pop '('
            }else{
                if(st.isEmpty()){
                    st.push(ch);
                }else if(st.peek() == '('){
                    st.push(ch);
                }
                else{
                    int curr = getPrecedence(ch);
                    int prev = getPrecedence(st.peek());

                    if(curr > prev){
                        st.push(ch);
                    }else{
                        if(!st.isEmpty()){
                            while(getPrecedence(st.peek()) >= curr){
                                sb.append(st.peek());
                                st.pop();
                                st.push(ch);
                            }
                        }

                    }
                }
            }
        }

        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        return sb.toString();
    }

    public int getPrecedence(char ch){
        if(ch == '^')
            return 3;
        else if(ch == '*' || ch == '/')
            return 2;
        else
            return 1;
    }
}
