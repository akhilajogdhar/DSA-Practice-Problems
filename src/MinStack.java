//import java.util.*;
//
//public class MinStack {
//    //input = {2,3,4,5,6,1}
//    static int find_rotation(int[] input){
//        int low = 0, answer =0;
//        int high = input.length;
//        int mid = (low+high)/2;
//        while(low<=high && mid>=low){
//            if(input[mid]>input[mid+1]){
//                mid++;
//                answer = (input.length-1) -mid;
//                break;
//            }else{
//                mid = mid-1;
//            }
//            System.out.println("Answer:"+ answer + "mid:"+mid);
//        }
//
//        return answer;
//    }
//
//    //2,3,1,2,4,3 target =7 output =2 (3,4)
//    public static int minSubArrayLen(int target, int[] nums) {
//        int left =0,right=0, sum=0,i=0;
//        int shortest = Integer.MAX_VALUE;
//
//        while(right<nums.length){
//            sum+=nums[right];
//
//            if(sum>=target){
//                while(sum>=target){
//                    sum = sum-nums[left];
//                    left--;
//                }
//                shortest = Math.min(shortest, (right-left+2));
//
//            }
//            right++;
//        }
//        return shortest;
//    }
//
//    //Input: s = "abcabcbb"
//    //Output: 3
//    //Explanation: The answer is "abc", with the length of 3.
//    public static int lengthOfLongestSubstring(String s) {
//        int longest=0;
//        int left=0, right=0;
//        Set<Character> set = new HashSet<Character>();
//        System.out.println("length:"+ s.length());
//        while(right<s.length()){
//
//            if(!set.contains(s.charAt(right))){
//                set.add(s.charAt(right));
//                right++;
//                longest = Math.max(longest, set.size()); //right-left+1
//
//            }else{
//
//                set.remove(Character.valueOf(s.charAt(left)));
//                left++;
//                //set.add(s.charAt(right));
//            }
//        }
//        return longest;
//    }
//
//    //    Input: haystack = "adbutsad", needle = "sad"
//    //    Output: 0
//
//    //    Input: haystack = "leetcode", needle = "leeto"
//    //    Output: -1
//    static int strStr(String haystack, String needle) {
//        int index = -1;
//        for (int i = 0; i < haystack.length() - needle.length() + 1; i++) {
//            if (haystack.charAt(i) == needle.charAt(0)) {
//                if (haystack.substring(i,  i+needle.length()).equals(needle)) {
//                    return i;
//                }
//            }
//        }
//        return index;
//    }
//
//    //Input: nums = [1,2,3,4,5,6,7], k = 3
//    static void rotate(int[] nums, int k) {
//        k=k% nums.length;
//        System.out.println(k);
//        if(k<0){
//            k=k+nums.length;
//        }
//        reverse(nums,nums.length-k, nums.length-1);
//        reverse(nums,0,nums.length-k-1);
//        reverse(nums, 0, nums.length-1);
//        for(int i=0;i<nums.length;i++){
//            System.out.println(nums[i]);
//        }
//
//    }
//
//    static void reverse(int[] arr, int i, int j){
//       while(i<j){
//            //System.out.println("inside loop:"+arr[n-i-1]);
//            int temp = arr[i];
//            arr[i] = arr[j];
//            arr[j] = temp;
//            i++;
//            j--;
//        }
//    }
//
//    //Input: prices = [7,1,5,3,6,4]
//    //Output: 5
//    //1,4,2
//    //1,2 2,1
//    static int maxProfit(int[] prices) {
//        int output=0;
//        int low=0, right = prices.length-1, n =prices.length-1;
//        int buy = prices[low], sell = prices[right];
//        System.out.println("buy"+buy);
//        System.out.println("sell"+sell);
//        //System.out.println("sell-buy:"+(1-2));
//        while(low<right && n>0){
//
//            if(buy>prices[low+1]){
//                buy = prices[low+1];
//                low++;
//            }
//            if(sell<prices[right-1]){
//                sell = prices[right-1];
//                right--;
//            }
////            int  temp = (buy-sell);
////            System.out.println(temp);
//            output = Math.max(output, (sell-buy));
////            System.out.println("sell-buy:"+Math.abs(sell-buy));
////            System.out.println("output:"+output);
//            n--;
//        }
//        return output;
//    }
//
//    static  int removeDuplicates(int[] nums) {
//        int j =0;
//        for(int i =0;i<nums.length-1;i++){
//            if(nums[i] != nums[i+1]) {
//                System.out.println(nums[i]);
//                nums[j] = nums[i];
//                j++;
//            }
//        }
//        nums[j++] = nums[nums.length-1];
//
//        return j;
//    }
//
//    //[1,1,1,2,2,3]
//    static int removeDuplicates_2(int[] nums) {
//        int i =0;
//        for (int n : nums) {
//            System.out.println(i);
//            if (i < 2 || n > nums[i - 2])
//                nums[i++] = n;
//        }
//        return i;
//    }
//
//    //    Input: prices = [7,1,5,3,6,4]
//    //    Output: 7
//    //    Explanation: Buy on day 2 (price = 1) and sell on day 3 (price = 5), profit = 5-1 = 4.
//    //    Then buy on day 4 (price = 3) and sell on day 5 (price = 6), profit = 6-3 = 3.
//    //    Total profit is 4 + 3 = 7.
//    public static int maxProfit_2(int[] prices) {
//        int profit = 0;int buy =0, sell =0;
//        int min = prices[0];
//        for(int i=1;i<prices.length;i++){
//            if(min > prices[i]){
//                min = prices[i];
//                System.out.println("buy"+buy);
//                //min = Math.min(min, buy);
//            }else {
//                profit = Math.max(profit, prices[i] - buy);
//                System.out.println("profit"+profit);
//            }
//        }
//
//        return profit;
//    }
//    public int findKthLargest(int[] nums, int k) {
//        PriorityQueue<Integer> pq = new PriorityQueue<>();
//        for(int n:nums){
//            pq.add(n);
//            if (pq.size() > k) {
//                pq.poll();
//            }
//
//        }
//      return pq.poll();
//    }
//
//    public List<List<String>> groupAnagrams(String[] strs) {
//        Map<String, List<String>> map = new HashMap<>();
//        for(String s: strs){
//            String hash = findHash(s);
//            if(!map.containsKey(hash)){
//                map.put(hash,new ArrayList<String>());
//            }
//            map.get(hash).add(s);
//
//        }
//
//        for(String k:map.keySet()){
//            Collections.sort(map.get(k));
//        }
//        // Map.Entry<String, List<String>> entry = map.entrySet();
//        // List<List<String>> output = entry.getValues();
//        return new ArrayList<List<String>>(map.values());
//    }
//
//  //  Enum implements
//
//    public static String findHash(String st){
//        //TreeMap<K,V>
//        char[] chArray = st.toCharArray();
//        Arrays.sort(chArray);
//        return String.valueOf(chArray);
//    }
//
//
//    //1,2,3   k=3
//    public static int subArray(int[] nums, int k){
//        Map<Integer, Integer> map = new HashMap<>();
//        map.put(0,1);
//        int answer = 0;
//        int prefixSum = 0;
//        for(int n : nums){
//            prefixSum = prefixSum+n;
//            System.out.println("PrefixSum::"+prefixSum);
//            if(map.containsKey(prefixSum-k))
//                answer += map.get(prefixSum-k);
//            map.put(prefixSum, map.getOrDefault(prefixSum, 0)+1);
//            System.out.println("Put ops::"+map.getOrDefault(prefixSum, 0)+1);
//        }
//
//        return answer;
//    }
//
//    public int maxValue(int n, int index, int maxSum) {
//        long emptyR = n-index-1;
//        long emptyL = index;
//
//
//        long high = maxSum;
//        long low = 1;
//        long res =0;
//
//        while(low<=high){
//            long mid = (high-low)/2 + 1;
//            System.out.println(low+ ":"+high+":"+mid);
//            long leftsum = 0, rightsum =0;
//            long el= mid-1;
//
//            long ca = (el*(el+1))/2;
//            if(emptyR<=el)
//                rightsum = ca - ((el-emptyR)*(el-emptyR+1))/2;
//            else
//                rightsum = ca - (emptyR-el);
//
//            if(emptyL<=el)
//                leftsum = ca - ((el-emptyL)*(el-emptyL+1))/2;
//            else
//                leftsum = ca - (emptyL-el);
//
//            long sum = leftsum +mid+rightsum;
//
//            if(sum<=maxSum){
//                low = mid+1;
//                res=mid;
//            }else
//                high = mid-1;
//        }
//
//        return (int)res;
//    }
//
//    //
//    public int coinChange(int[] coins, int amount) {
//
//        int[] dp = new int[amount+1];
//        Arrays.fill(dp, amount+1);
//
//        dp[0] = 0;
//        for(int i=1;i<=amount;i++){
//            for(int c: coins){
//                if(i-c>=0){
//                    dp[i] = dp[i] > (dp[i-c]+1)? (dp[i-c]+1):dp[i];
//                }
//            }
//        }
//
//        return dp[amount] == (amount+1) ? -1: dp[amount];
//    }
//
//    public static String decodeString(String s) {
//        Stack<Character> st = new Stack<>();
//        for(int i =0; i<s.length();i++){
//            if(s.charAt(i) != ']'){
//                st.push(s.charAt(i));
//            }else{
//                List<Character> decodedSt = new ArrayList<>();
//                while(st.peek() != '['){
//                    decodedSt.add(st.pop());
//                }
//
//                st.pop();
//                int k =0, base=1;
//                while(!st.isEmpty() && Character.isDigit(st.peek())){
//                    k= k+(st.pop() - '0') * base;
//                    System.out.println("k:"+k);
//                    base =base*10;
//                    System.out.println("base:"+base);
//                }
//
//                while(k != 0){
//                    for(int j = decodedSt.size()-1; j>=0;j--){
//                        System.out.println("decodedSt.get(j)):"+decodedSt.get(j));
//                        st.push(decodedSt.get(j));
//                    }
//                    k--;
//                }
//            }//end of else
//        }//enf of for
//
//        char[] res = new char[st.size()];
//        for(int i=res.length -1; i>=0;i--){
//            res[i] =st.pop();
//        }
//        return new String(res);
//    }
//
//    public int minMeetingRooms(int[][] intervals) {
//        int usedRooms  =0;
//        int[] start = new int[intervals.length];
//        int[] end = new int[intervals.length];
//
//        for(int i =0;i<intervals.length; i++){
//            start[i] = intervals[i][0];
//            end[i] =intervals[0][1];
//        }
//        Arrays.sort(start);
//        Arrays.sort(end);
//        int sptr = 0, eptr = 0;
//
//        while(sptr< intervals.length){
//            if(start[sptr]>end[eptr]){
//                usedRooms += usedRooms;
//                eptr++;
//            }else{
//                usedRooms -=usedRooms;
//                sptr++;
//            }
//        }
//        return usedRooms;
//    }
//
////    Input: strs = ["eat","tea","tan","ate","nat","bat"]
////    Output: [["bat"],["nat","tan"],["ate","eat","tea"]]
////    public List<List<String>> groupAnagrams(String[] strs) {
////        for(String ){
////
////        }
////    }
//
//
////    Input: word1 = "abcdeef", word2 = "abaaacc"
////    Output: true
////    Explanation: The differences between the frequencies of each letter in word1 and word2 are at most 3:
////            - 'a' appears 1 time in word1 and 4 times in word2. The difference is 3.
////            - 'b' appears 1 time in word1 and 1 time in word2. The difference is 0.
////            - 'c' appears 1 time in word1 and 2 times in word2. The difference is 1.
////            - 'd' appears 1 time in word1 and 0 times in word2. The difference is 1.
////            - 'e' appears 2 times in word1 and 0 times in word2. The difference is 2.
////            - 'f' appears 1 time in word1 and 0 times in word2. The difference is 1.
//    public boolean checkAlmostEqual(String word1, String word2){
//        int[] count = new int[26];
//        for(int i=0;i<word1.length();i++){
//            count[word1.charAt(i) -'a']++;
//            count[word2.charAt(i) - 'a']--;
//        }
//
//        for(int j=0;j<26;j++){
//            if(Math.abs(count[i]) >3){
//                return false;
//            }
//        }
//        return true;
//    }
//    public static void main(String[] args) {
////        int [] input = {1,2,3};
////        int[][] intervals = {};
////        String s = "1001101";
////        s.indexOf("10");
////        System.out.println(s.indexOf("01"));
////        int[] start = new int[intervals.length];
////        //int ans =removeDuplicates_2(input);
////        //int ans = maxProfit_2(input);
////        //int ans = removeDuplicates(input);
////
////        int ans = subArray(input, 3);
//        String s = "3[a]2[bc]";
//        //String ans = decodeString(s);
//        //System.out.println("hfhg"+ans);
////        int k =0;
////        for (char ch : s.toCharArray()) {
////            if (Character.isDigit(ch)) {
////                k = k * 10 + ch - '0';
////                System.out.println(ch-'0');
////                System.out.println(k);
////            }
////        }
//        String word1 = "abaa";
//        int[] cnt = new int[26];
//
//        for (int i = 0; i < word1.length(); i++) {
//            System.out.println(cnt[2]);
//            //System.out.println(word1.charAt(i) - 'a');
//            //System.out.println(cnt[word1.charAt(i) - 'a']);
//            cnt[word1.charAt(i) - 'a']++;
//            //cnt[word2.charAt(i) - 'a']--;
//        }
//        //reverse(input);
//        //rotate(input, 3);
////        int ans = find_rotation(input);
////        System.out.println("Number of rotations::"+ ans);
////        int shortest =minSubArrayLen(7, input);
////        System.out.println("Shortest subarray length::"+ ans);
////        int longest = lengthOfLongestSubstring("abacdabcbb");
////        System.out.println(longest);
////            int ans = strStr("leetcode","leetd" );
////            System.out.println(ans);
//
//    }
//
//
//}
