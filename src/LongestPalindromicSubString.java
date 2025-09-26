public class LongestPalindromicSubString {
    public String getLongestPalindrome(String str){
        String res = "";
        int currLength = 0;
        for(int i=0;i<str.length();i++){

            if(isPalindrome(str,i-currLength-1,i)){
                System.out.println(i+" iteration:"+ (i-currLength-1));
                res = str.substring(i-currLength-1,i+1);
                currLength = currLength+2;
            }

            else if(isPalindrome(str,i-currLength,i)){
                System.out.println(i+" else iteration:"+ (i-currLength));
                res = str.substring(i-currLength,i+1);
                System.out.println(res);
                currLength = currLength+1;
            }
            //System.out.println(res);
        }
        return res;
    }

    public boolean isPalindrome(String input, int start, int end){
        if(start<0) return false;
        while(start<=end){
            if(input.charAt(start++) != input.charAt(end--))
                return false;
        }
        return true;
    }
    public static void main(String[] args) {
        LongestPalindromicSubString lps = new LongestPalindromicSubString();
        System.out.println(lps.getLongestPalindrome("babad"));
    }
}
