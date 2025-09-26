import java.util.Arrays;
import java.util.Comparator;

public class SortByBits {

    public void sortBits(int[] arr){
        Integer[] nums = Arrays.stream(arr).boxed().toArray(Integer[]::new);
        Comparator<Integer> cust = new CustomComparator();
        Arrays.sort(nums, cust);

        for(int i = 0;i<nums.length;i++){
            System.out.println(nums[i]);
        }

        int[] out = Arrays.stream(nums).mapToInt(Integer::intValue).toArray();
    }

    public class CustomComparator implements Comparator<Integer>{

        @Override
        public int compare(Integer o1, Integer o2) {
            if(Integer.bitCount(o1) == Integer.bitCount(o2)){
                return o1-o2;
            }
            return Integer.bitCount(o1) -Integer.bitCount(o2);
        }
    }

    public boolean checkAlmostEquivalent(String word1, String word2) {
        int[] cnt = new int[26];

        for (int i = 0; i < word1.length(); i++) {
            System.out.println(word1.charAt(i) - 'a');
            cnt[word1.charAt(i) - 'a']++;
            System.out.println(cnt[i]);
            cnt[word2.charAt(i) - 'a']--;
            System.out.println(cnt[i]);
        }

        for (int i = 0; i < 26; i++) {
            if (Math.abs(cnt[i]) > 3) {
                return false;
            }
        }

        return true;
    }

    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode fast = head, slow = head;
        for (int i = 0; i < n; i++) fast = fast.next;
        System.out.println(fast.val);
        if (fast == null) return head.next;
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return head;
    }

    public void sortColors(int[] nums) {
        int low =0, mid =0, high = nums.length-1;
        int temp;
        while(mid<=high){
            if(nums[mid]==0){
                //System.out.println("------------"+nums[mid]+":"+nums[low] );

                temp = nums[mid];
                nums[mid]=nums[low];
                nums[low]=temp;
                //System.out.println("After"+nums[mid]+":"+nums[low] );
                mid++;
                low++;
            } else if (nums[mid] == 1) {
                mid++;
            } else if (nums[mid] == 2) {
               // System.out.println("before"+nums[mid]+":"+nums[high] );
                temp = nums[mid];
                nums[mid]=nums[high];
                nums[high]=temp;
                high--;
            }
        }

        for(int i =0;i< nums.length;i++){
            System.out.println(nums[i]);
        }
    }

    public void swap(int n, int m){
        System.out.println("swap1"+n+":"+m );
        int temp = n;
                n=m;
                m=temp;

        System.out.println("swap2"+n+":"+m );
    }

    public int[] sortByBits(int[] arr) {
        Integer[] nums = Arrays.stream(arr).boxed().toArray(Integer[]::new);
        Comparator<Integer> comparator = new CustomComparatorBits();
        Arrays.sort(nums, comparator);
        return Arrays.stream(nums).mapToInt(Integer::intValue).toArray();
    }

    class CustomComparatorBits implements Comparator<Integer> {
        @Override
        public int compare(Integer a, Integer b) {
            if (Integer.bitCount(a) == Integer.bitCount(b)) {
                return a - b;
            }

            return Integer.bitCount(a) - Integer.bitCount(b);
        }
    }

    public String addStrings(String num1, String num2) {
        int carry = 0, sum=0;
        StringBuilder output = new StringBuilder();
        int i=num1.length()-1, j= num2.length()-1;
        while(i>=0 || j>=0){
            int a = i>= 0 ? num1.charAt(i)-'0': 0;
            int b = j>= 0 ? num2.charAt(j)-'0': 0;
            sum = (a+b+carry)%10;
            carry = (a+b+carry)/10;
            output.append(sum);
            i--;j--;
        }

        if(carry !=0){
            output.append(carry);
        }

        return output.reverse().toString();
    }


    public static void main(String[] args) {
        SortByBits obj = new SortByBits();
        int[] arr = {0,1,2,3,4,5,6,7,8};
        //obj.sortBits(arr);
        //boolean ans = obj.checkAlmostEquivalent("cdeef","aaacc");
//        ListNode node = {1,2,3,4,5};
//        obj.removeNthFromEnd([1,2,3,4,5], 2);
        int[] nums= {2,2,0,2,1,2,1,0};
        obj.sortColors(nums);
    }
}
