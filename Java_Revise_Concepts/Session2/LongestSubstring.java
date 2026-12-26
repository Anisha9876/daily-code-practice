package Java_Revise_Concepts.Session2;

import java.util.HashSet;

public class LongestSubstring {
    public static void main(String[] args) {
        String str = "abcabcbb";
        int left=0,right=0;
        HashSet<Character> set =new HashSet<>();
        String ans="";
        int maxLen=0;
        while(right<str.length() && left<=right){
            char a =str.charAt(right);
            while(set.contains(a)){
                set.remove(str.charAt(left));
                left++;
            }
            set.add(a);

            int windowLength=right-left+1;
            if(windowLength>maxLen){
                maxLen=windowLength;
                ans = str.substring(left, right + 1);
            }
            right++;

        }
        System.out.println(maxLen+" "+ans);
    }
}
