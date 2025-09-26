import java.util.*;

public class Contest3Practice {
    public int fact(int A){
        if(A<=1)
            return 1;
        else
            return fact(A-1)*A;
    }

    public int fib(int A){
        if(A==0 || A==1)
            return 1;
        return fib(A-1)+fib(A-2);
    }

    public void printA(int A){
        if(A==0)
            return;

        System.out.println(A+" ");
        printA(A-1);
    }

    public int sumOfDigits(int A){
        if(A==0)
            return A;
        return (A%10+ sumOfDigits(A/10));
    }

    public int checkPalindrome(String s){
        if(s.length()==1)
            return 1;

        if(palindrome(s,0))
            return 1;
        else
            return 0;
    }

    private boolean palindrome(String s, int i) {
        if(i>s.length()/2)
            return true;
        return (s.charAt(i)==s.charAt(s.length()-i-1) && palindrome(s, i+1));

    }

    public int pow(int A, int B, int C){
        if(A==0)
            return 0;

        if(B==0)
            return 1;

        long ans = pow(A, B/2, C)%C;

        ans = (ans*ans)%C;

        if(B%2!=0)
            ans = (ans*A)%C;

        if(A<0)
            ans = (ans+C)%C;

        return (int)ans;
    }

    public int kthSymbol(int n, int k){
        if(n==0 || k==0)
            return 0;

        int p = kthSymbol(n-1, k/2);

        if(k%2==0)
            return p;
        else
            return 1-p;
    }

    public int magicNumber(int A){
        if(A==0)
            return 0;

        if(isMagicNum(A)==1)
            return 1;
        else
            return 0;
    }

    private int isMagicNum(int a) {
        if(a==0)
            return 0;

        return a%9 == 0 ? 9: (a%9);
    }

    public int deleteOne(int[] A){
        int[] pfgcd = getPfGcd(A);
        int[] sfgcd = getSfGcd(A);

        int ans=0;
        for(int i=0; i<A.length; i++){
            int left = 0;
            if(i>0)
                left = pfgcd[i-1];

            int right =0;
            if(i<A.length-1)
                right = sfgcd[i+1];

            int value = gcd(left, right);
            ans = ans>value ? ans: value;
        }

        return ans;
    }

    private int[] getSfGcd(int[] a) {
        int[] sfgcd = new int[a.length];
        int ans=0;
        for(int i=a.length-1; i>=0; i--){
            ans = gcd(ans, a[i]);
            sfgcd[i]=ans;
        }
        return sfgcd;
    }

    private int[] getPfGcd(int[] a) {

        int[] pfgcd = new int[a.length];
        int ans=0;
        for(int i=0; i<a.length; i++){
            ans = gcd(ans, a[i]);
            pfgcd[i]=ans;
        }
        return pfgcd;
    }

    public int gcd(int a, int b){
        if(b==0)
            return a;
        else
            return gcd(b, a%b);
    }

    public int modSum(int[] A){
        int[] freq = new int[1001];
        long mod = 1000000007;
        long ans=0;

        for(int i=0; i<A.length; i++){
            freq[A[i]]++;
        }

        for(int i=1; i<=1000; i++){
            for(int j=1; j<=1000; j++){
                int value = (i%j);
                long temp = (value*freq[i]*freq[j]);

                 ans= ((temp%mod)+(ans%mod))%mod;
            }
        }

        return (int)ans;
    }

    public ArrayList<Integer> countOFDivisors(ArrayList<Integer> A){
        int[] smallestFactor = new int[100000];

        // initialise array with numbers
        for(int i=0; i<smallestFactor.length; i++){
            smallestFactor[i] = i;
        }

        //mark elements
        for(int i=2; i*i<=smallestFactor.length; i++){
            for(int j=i*i; j<=smallestFactor.length; j=j+i){
                if(smallestFactor[j]==j)
                    smallestFactor[j]=i;
            }
        }

        ArrayList<Integer> list = new ArrayList<>();
        for(int i=2; i<A.size(); i++){
            int n = A.get(i);
            int ans=1;
            while(n>1){
                int s = smallestFactor[A.get(i)];
                int count=0;
                while(n%s==0){
                    n=n/s;
                    count++;
                }
                ans = ans*(count+1);
            }
            list.add(ans);
        }
        return list;
    }

    public int testst(ArrayList<Integer> A){
        long[] pf = new long[A.size()];
        pf[0] = A.get(0);
        for(int i = 1; i < A.size(); i++){
            pf[i] = A.get(i) + pf[i - 1];
        }
        HashSet<Long> hs = new HashSet<>();
        hs.add(0L);
        for(int i = 0 ; i < pf.length; i++){
            if(hs.contains(pf[i])){
                return 1;
            }
            else{
                hs.add(pf[i]);
            }
        }
        return 0;
    }

    public int subArrSum(int[] A) {

        //int n = A.length;
        long sum=0l;
        //int mod=1000000007;

        HashMap<Long,Integer> map = new HashMap<Long, Integer>();
        map.put(sum, -1);

        int longest=0;
        int dist=0;
        for(int i=0; i<A.length; i++){
            sum += A[i];
            if(map.containsKey(sum)){
                dist = i-map.get(sum);
                longest = Math.max(dist, longest);
            }
            map.put(sum, i);
        }
        return longest;
    }

    public int[] topKFrequent(int[] nums, int k) {

        if(nums.length == k)
            return nums;
        Map<Integer,Integer> map = new HashMap<Integer, Integer>();

        for(int n : nums){
            map.put(n, map.getOrDefault(n,0)+1);
        }

        // Queue<Integer> pq = new PriorityQueue<Integer>((n1,n2)-> map.get(n1)-map.get(n2));

        // for(int key: map.keySet()){
        //     pq.add(key);
        //     if(pq.size()>k)
        //         pq.poll();
        // }

        int[] out = new int[k];
        int i=0;
        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            int val = entry.getValue();
            if(val>=k){
                out[i++] = entry.getKey();
            }
        }
        // for(int i =k-1;i>=0;i--){
        //     out[i] = pq.poll();
        // }

        //1000,000,007
        return out;
    }

    public int solve1234(int[] A) {
        //int n = A.length;
        int low=0, high=A.length;
        int mid= (low+high)/2;

        System.out.println(low+":"+mid+":"+high);

        int[] C= new int[mid-low+1];
        C = Arrays.copyOfRange(A, low, mid);

        for(int a: C){
            System.out.println(a);
        }
        int[] B= new int[high-mid];
        System.out.println(B.length);
        B = Arrays.copyOfRange(A, mid, high);

        for(int a: B){
            System.out.println(a);
        }

        long count=0;
        int i=0, j=0, k=0;
        int n = C.length, m=B.length;
        while(i<n && j<m){
            if(C[i]<=B[j]){
                A[k]=C[i];
                i++;
            }else{
                A[k]=B[j];
                j++;

                count += (n-i);
            }
            k++;
        }

        while(i<n){
            A[k++] = C[i++];
        }

        while(j<m){
            A[k++] = B[j++];
        }

        int mod=1000000007;
        System.out.println(count);
        return (int)count%mod;
    }

    public static void main(String[] args) {
        Contest3Practice c = new Contest3Practice();
        //c.printA(5);
        int[] A = {9,-20,-11,-8,-4,2,-12,14,1};
        int[] B = {3, 4, 1, 2};
        c.solve1234(B);
//        int l = c.subArrSum(A);
//        System.out.println(l);
    }
}
