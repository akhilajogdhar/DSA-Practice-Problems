//import java.util.*;
//
//public class Practice {
//
//    public int search(int nums[], int target){
//        int index = -1;
//        int low = 0;
//        int high = nums.length-1;
//
//        while(low <= high){
//            int mid = (low+high)/2;
//            if(target == nums[mid]){
//               return mid;
//            }
//
//            if(nums[low] <= nums[mid]) {
//                if(target < nums[mid] && target >= nums[low])
//                       high = mid-1;
//                    else
//                        low = mid+1;
//
//            }
//
//            if(nums[mid] <= nums[high]) {
//                if(target > nums[mid] && target <= nums[high])
//                    low = mid+1;
//                else
//                    high = mid -1;
//              }
//            }
//        return index;
//    }
//
//     public int longestConsecutive(int nums[]) {
//
//         Map<Integer, Integer> map = new HashMap<>();
//         int ans = 0;
//         Arrays.sort(nums);
//         for(int i: nums) {
//             //System.out.println(map.getOrDefault(i-1,0));
//            System.out.println("key:"+i);
//             System.out.println( map.getOrDefault(i-1,0)+1);
//             map.put(i, map.getOrDefault(i-1,0)+1);
//             System.out.println("Vaule is :" +map.get(i));
//             //System.out.println(ans);
//             ans = Math.max(ans, map.get(i));
//         }
//         return ans;
//     }
//
//     public int[] moveZeros(int arr[]){
//        int j =0;
//
//        for(int num : arr){
//            if(num != 0 ){
//                arr[j] = num;
//                j = j+1;
//            }
//        }
//
//        for(int i =j; i< arr.length; i++){
//            arr[i] = 0;
//        }
//        return arr;
//     }
//
//    public int removeDuplicates(int[] nums) {
//        Map<Integer, Integer> map = new HashMap<>();
//        int unique = 0;
//        for(int num: nums){
//            map.put(num, map.getOrDefault(num,0)+1 );
//        }
//        System.out.println(map.size());
//
//        return unique;
//    }
//
//    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
//        if(list1 == null)
//            return list2;
//        if(list2 == null)
//            return list1;
//        ListNode res = new ListNode();
//        while (list1 != null && list2 != null){
//            if(list1.val < list2.val){
//                res.val = list1.val;
//                list1 = list1.next;
//            }else{
//                res.val = list2.val;
//                list2 = list2.next;
//            }
//            res= res.next;
//        }
//        return res;
//    }
//
//    public int majorityEle(int[] arr){
//        int major_ele = 0;
//        int major_count = arr.length/2;
//        int val = 0;
//        Arrays.stream(arr).sorted();
//        Map<Integer, Integer> map = new HashMap<>();
//        for(int i = 0; i< arr.length; i++){
//            if(map.containsKey(arr[i])){
//                 val = map.get(arr[i]);
//                System.out.println(val);
//                if(val >= major_count) {
//                    major_ele = val;
//                    return major_ele;
//                }
//                else
//                   map.put(arr[i], val+1);
//            }else {
//                map.put(arr[i], 1);
//            }
//        }
//
//        return major_ele;
//    }
//
//    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
//        Map<Integer, Integer> map = new HashMap<>();
//        for(int k : nums3)
//            for(int l : nums4)
//                map.put(k+l, map.getOrDefault(k+l, 0)+1);
//
//        int count  =0;
//        for(int i : nums1)
//            for(int j : nums2)
//                count = count +  map.getOrDefault(-(i+j), 0);
//
//        return count;
//    }
//
//    int remove_duplicate(int A[],int N){
//        int[] out=new int[N];
//        int j =0,count=1;
//        out[j]= A[0];
//       // System.out.println(A[0]+" "+out[j]);
//        for(int i =0;i<=N-2;i++){
//            if(A[i] == A[i+1])
//                continue;
//            else {  //System.out.println(A[i+1]);
//                out[++j] = A[i + 1];
//                count++;
//            }
//        }
//        for(int k=0;k< out.length; k++){
//            System.out.println(out[k]);
//        }
//        return count;
//    }
//
//    public static long countKdivPairs(int arr[], int n, int k)
//    {
//        Map<Integer, Integer> map = new HashMap<>();
//        int count=0;
// //2, 2, 1, 7, 5, 3
//        for(int i=0;i<n;i++){
//            int rem = arr[i] % k; // 2/4 =2   1/4=1   7/4=3  5/4=1  3/4=3
//            if(rem == 0){
//                if(map.containsKey(rem))
//                count = count + map.get(rem);
//            }else{
//                if(map.containsKey(k-rem)) //4-1  4-3
//                    count = count + map.get(k-rem); //2 3 4 5
//            }
//            map.put(rem, map.getOrDefault(rem,0)+1); //2,1    2,2  1,1  3,2
//        }
//        return count;
//    }
//
//
//    static boolean hasArrayTwoCandidates(int arr[], int n, int x) {
//        boolean ans = false;
//        int len = arr.length;
//        Map<Integer, Integer> map = new HashMap<>();
//        for(int i=0;i<n;i++){
//            int diff = x-arr[i];
//            if(map.containsKey(diff))
//                map.put(arr[i],map.getOrDefault(arr[i],0)+1);
//            else
//                map.put(arr[i],1);
//
//        }//end of for
//        for(Map.Entry<Integer,Integer> m:map.entrySet()){
//            System.out.println("Key:"+m.getKey()+"value:"+ m.getValue());
//        }
//        return ans;
//    }
//
//    public static void merge(int[] nums1, int m, int[] nums2, int n) {
//        int[] res = new int[nums1.length +nums2.length];
//        int k=0,i=0,j=0;
//        while(i<nums1.length & j<nums2.length){
//            if (nums1[i] < nums2[j])
//                res[k++] = nums1[i++];
//            else
//                res[k++] = nums2[j++];
//        }//end of while
//        while(i<m){
//            res[k++]=nums1[i++];
//        }
//        while(j<n){
//            res[k++]=nums2[j++];
//        }
//
//        for(int l=0;l<res.length;l++){
//            System.out.println(res[l]);
//        }
//        //return
//    }
//
//    public int removeElement(int[] nums, int val) {
//        int index=0;
//        for(int i=0; i<nums.length; i++){
//            if(nums[i] != val){
//                nums[index]=nums[i];
//                index++;
//            }
//        }
//        System.out.println(index);
//        return index;
//    }
//
//    public static int findGcd(int a, int b){
//        if(a<b)
//            return findGcd(b,a);
//        if(a%b ==0) {
//            return b;
//        }
//        return findGcd(b, a%b);
//    }
//
//    ArrayList<Long> find(long arr[], int n, int x)
//    {
//        ArrayList<Long> list = new ArrayList<>();
//        int left = getIndex(arr, n, x);
//        int right = getIndex(arr, n, x);
//
//        while(left>=0 && arr[left]==x){
//            left--;
//        }
//        while(right>=0 && arr[right]==x){
//            right--;
//        }
//
//        list.add(arr[left+1]);
//
//        list.add(arr[right-1]);
//
//        return list;
//    }
//
//    int getIndex(long arr[], int n, int x){
//        int mid, low =0, high = n-1;
//        while(low<=high){
//            mid = (high-low)/2;
//            if(x==arr[mid])
//                return mid;
//            else if(x<arr[mid])
//                high = mid-1;
//            else
//                low=mid+1;
//        }
//        return low;
//    }
//
//    public boolean canJump(int[] nums) {
//        //{2,3,1,1,4}
//
//        int index=nums.length-1;
//        for(int i = nums.length-1;i>=0;i--){
//            if(i+nums[i] >= index) {
//                index = i;
//            }
//        }
//        if(index==0)
//            return true;
//        else
//         return false;
//    }
//
//    public boolean isPalindrome(String s) {
//        s=s.toLowerCase();
//        StringBuffer str = new StringBuffer(s.length());
//        for(int i=0;i<=s.length()-1;i++){
//            if(Character.isAlphabetic(s.charAt(i))){
//                str.append(s.charAt(i));
//            }
//        }
//        System.out.println("String to check:"+str.toString());
//        for(int j=0,k=str.length()-1; j<str.length()/2;j++,k--){
//            if(str.charAt(j)==str.charAt(k))
//                continue;
//           else
//                return false;
//        }
//        return true;
//    }
//
//    public static void main(String[] args) {
//        Practice pr = new Practice();
//        ala
//        //pr.longestConsecutive(nums);
//        System.out.println(Arrays.stream(nums).sorted());
//        int[] nums1 = {2,3,1,1,4};
//        int[] nums2 = {2,5,6};
//        //merge(nums1, 3, nums2, 3);
//        pr.canJump(nums1);
//        //int val = pr.remove_duplicate(nums, 5);
//        //int val = pr.majorityEle(nums);
//        //long val = countKdivPairs(nums, 6,4);
//        //hasArrayTwoCandidates(nums,5,5);
//        //System.out.println(val);
//        //System.out.println(2%4);
////        int out[] = pr.moveZeros(nums);
////        for(int n : out){
////            System.out.println(n);
////        }
//        //pr.removeDuplicates(nums);
//
//        Stack<Integer> st = new Stack<>();
//
//
//
//    }
//}
