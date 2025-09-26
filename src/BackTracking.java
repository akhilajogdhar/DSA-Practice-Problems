import java.awt.image.AreaAveragingScaleFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class BackTracking {

    public ArrayList<String> generateParanthesis(int A){
        ArrayList<String> ans = new ArrayList<>();
        generateRecursively(ans, "", A, 0, 0);
        return ans;
    }
    public void generateRecursively(ArrayList<String> list, String str, int A, int open, int close){
        if(str.length() == 2*A) {
            list.add(str);
            return;
        }

        if(open<A)
            generateRecursively(list, str+"(", A, open+1, close);

        if(close<open)
            generateRecursively(list, str+")", A, open, close+1);
    }

//    public ArrayList<ArrayList<Integer>> permute(ArrayList<Integer> A) {
//        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
//
//
//        boolean[] visited = new boolean[A.size()];
//        ArrayList<Integer> list = new ArrayList<>();
//
//        generatePermutations(A, ans, list, 0, visited);
//        return ans;
//    }
    public static void permute(int[] A) {
        int n = A.length;
        int len = factorial(n);
        int[][] ans = new int[len][];

        int[] final_ans = new int[len];
        boolean[] visited = new boolean[n];
        generatePermutations(A, final_ans, 0, visited);


    }

    private static int factorial(int n) {
        return (n == 1 || n == 0) ? 1 : n *
                factorial(n - 1);
    }


    public static void generatePermutations(int[] A, int[] ans, int index, boolean[] visited){
        if(index == A.length){
            for(int i=0; i<ans.length; i++){
                System.out.println(ans[i]);
            }

            return;
        }

        for(int i=0; i<A.length; i++){
            if(visited[i]==false){
                visited[i]=true;
                ans[i] = A[i];
                generatePermutations(A, ans, index+1, visited);
                visited[i]=false;
            }
        }

    }

    public static void subset(int[] A){

    }
    public static ArrayList<String> letterCombinations(String A) {

        Map<Integer, String> chMap = new HashMap<>();
        chMap.put(0, "0");
        chMap.put(1, "1");
        chMap.put(2, "abc");
        chMap.put(3, "def");
        chMap.put(4, "ghi");
        chMap.put(5, "jkl");
        chMap.put(6, "mno");
        chMap.put(7, "pqrs");
        chMap.put(8, "tuv");
        chMap.put(9, "wxyz");

        ArrayList<String> ans = new ArrayList<>();
        StringBuilder currString = new StringBuilder();
        generateCombinations(ans, currString, A, 0, chMap);
        return ans;
    }

    public static void generateCombinations(ArrayList<String> ans, StringBuilder currString, String digits, int index, Map<Integer, String> chMap){
        if(index==digits.length()){
            ans.add(String.valueOf(currString));
            return;
        }

        int dig = digits.charAt(index)-'0';
        for(int i=0; i<chMap.get(dig).length(); i++){
            currString.append(chMap.get(dig).charAt(i));
            generateCombinations(ans, currString, digits, index+1, chMap);
            currString.deleteCharAt(index);
        }
    }

    public static ArrayList<ArrayList<Integer>> permute1(ArrayList<Integer> A) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        Map<Integer, Integer> frequency_map = new HashMap<>();

        for(int x:A){
            if(!frequency_map.containsKey(x))
                frequency_map.put(x,1);
            else
                frequency_map.put(x, frequency_map.getOrDefault(x,0)+1);
        }

        for(Map.Entry<Integer, Integer> entry: frequency_map.entrySet()){
            System.out.println(entry.getKey()+":"+entry.getValue());
        }

        generatePermutations(A.size(), A, frequency_map, ans, new ArrayList<>());
        return ans;
    }

    public int cpFact(int A, int B) {
        if(gcd(A,B)==1)
            return A;

        int x =removeCommonFactors(A,B);
        return x;


    }

    public int removeCommonFactors(int A, int B){
        if(gcd(A,B)==1){
            return A;
        }

        System.out.println("GCD val:"+gcd(A,B));
        A=(A/gcd(A,B));
        System.out.println("A val after division:"+A);
        return removeCommonFactors(A,B);

    }

    public int gcd(int A, int B){
        if(B==0)
            return A;
        else
            return gcd(B, A%B);
    }

    public static void generatePermutations(int n, ArrayList<Integer> A, Map<Integer, Integer> frequency_map, ArrayList<ArrayList<Integer>> ans, ArrayList<Integer> list){

        if(list.size() == n){
            ans.add(new ArrayList<>(list));
        }else{
            for(int i=0; i<A.size(); i++){
                System.out.println(A.get(i));
                if(frequency_map.containsKey(A.get(i))){
                    //deccrease frequency
                    //int val = frequency_map.get(A.get(i));
                    frequency_map.put(A.get(i), frequency_map.getOrDefault(A.get(i),0)-1);
                    System.out.println("After decreasing freq:"+frequency_map.get(A.get(i)));
                    //Add it to list
                    list.add(A.get(i));
                    generatePermutations(n, A, frequency_map, ans, list);
                    frequency_map.put(A.get(i), frequency_map.getOrDefault(A.get(i),0)+1);
                    list.remove(list.size()-1);
                }

            }
        }
    }

    public int[][] pascalTraiangle(int A) {

        int[][] ans = new int[A][A];

        if(A==0){
            int[][] ans1 = new int[1][1];
            ans1[0][0]=0;
            System.out.println(ans1[0][0]);
            return ans1;
        }

        ans[0][0] =1;
        for(int i=1; i<A; i++){
            ans[i][0]=1;
            ans[i][i]=1;

            for(int j=1; j<i; j++){
                ans[i][j] = ans[i-1][j-1]+ans[i-1][j];
            }
        }

        return ans;
    }

    public static int getTotalPrimtFactors(int N){
        int[] spf= getSmallestPrimeFactor(N);
        int ans=1;

        while(N>1){
            int s = spf[N];
            System.out.println("S value:"+s);
            int count=0;
            while(N%s==0){
                N=N/s;
                count++;
            }
            ans = ans*(count+1);
        }

        return ans;
    }

    private static int[] getSmallestPrimeFactor(int B) {
        int[] smallestFactor= new int[B+1];

        for(int i=2; i<=B; i++){
            smallestFactor[i]=i;
        }

        for(int i=2; i*i<=B; i++){
            if(smallestFactor[i]==i){
                for(int j=i*i; j<=B; j=j+i){
                    if(smallestFactor[j]==j){
                        smallestFactor[j]=i;
                    }
                }
            }
        }

        return smallestFactor;
    }

    public int findRank(String A){
        //String str = A;
        int rank=0;
        int mod=1000003;
        for(int i=0; i<A.length()-1; i++){
            int count=0;
            for(int j=i+1; j<A.length(); j++){
                if(A.charAt(j)< A.charAt(i)){
                    count++;
                }
            }
            rank += (count * fact(A.length()-i-1))%mod;
        }
        return (rank+1)%mod;
    }

    public int fact(int N){
        if(N==0 | N==1)
            return 1;
        else return (fact(N-1)*N)%1000003;
    }
    public static void main(String[] args) {
//        int[] A= {1,2,3};
//        ArrayList<Integer> B = new ArrayList<>();
//        B.add(1);
//        B.add(1);
//        B.add(3);
//        permute1(B);
        BackTracking bt = new BackTracking();
//        BackTracking bt2 = null;
//        System.out.println(bt2.hashCode());
        luckyNumbers(8);
        //System.out.println('A'-'0');
//        int x = bt.cpFact(30,12);
//        System.out.println(x);
//
//        StringBuffer s= new StringBuffer();
        //bt.pascalTraiangle(0);
        int A=20;
       // getTotalPrimtFactors(20);
        //primesum(4);

//        ArrayList<Integer> list = getPrimes(A);
//        for(int i=0; i<list.size(); i++){
//            if(list.contains(A- list.get(i))&& list.contains(list.get(i))){
//
//            }
//        }
//        Map<Integer, Integer> primeNums = new HashMap<>();
//        for(int i=2; i*i<=A; i++){
//            if(checkPrime(i)==true){
//                primeNums.put(i,1);
//            }
//        }
//
//        int[] arr = new int[2];
//        for(Map.Entry<Integer, Integer> entry : primeNums.entrySet()){
//                int n = entry.getKey();
//                if(primeNums.containsKey(A-n)){
//                    arr[0]=n;
//                    arr[1]=A-n;
//                }
//
//        }
    }
    public static ArrayList<Integer> primesum(int A) {

        ArrayList<Integer> ans = new ArrayList<>();
        ArrayList<Integer> list = getPrimes(A);

        for(int i=0; i<list.size(); i++){

            if(list.contains(A-list.get(i))){
                System.out.println(A-list.get(i));
                System.out.println(list.get(i));
                ans.add(list.get(i));
                ans.add(A-i);
                return ans;
            }
        }
        return ans;
    }

    private static ArrayList<Integer> getPrimes(int n) {
        boolean[] pr = new boolean[n+1];
        Arrays.fill(pr, true);
        pr[0] = false;
        pr[1] = false;
        for(int i=2; i*i<=n; i++){
            if(pr[i]==true){
                for(int j=i*i; j<=n; j=j+i){
                    pr[j]=false;
                }
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=2; i<n; i++){
            if(pr[i]==true)
                ans.add(i);
        }
        return ans;
    }

    public static int luckyNumbers(int A) {

        int[] pr= new int[A+1];
        Arrays.fill(pr, 0);


        for(int i=2; i<=A; i++){
            if(pr[i]==0){
                for(int j=i*i; j<=A; j=j+i){
                    pr[j]=pr[j]+1;
                    System.out.println("j:"+j+ "val:"+pr[j]);
                }
            }
        }

        int count=0;
        for(int i=2; i<=A; i++){
            System.out.println(pr[i]);

        }
        for(int i=2; i<=A; i++){
            if(pr[i]==2){
                System.out.println(pr[i]);
                count++;
            }

        }

        return count;
    }
}
