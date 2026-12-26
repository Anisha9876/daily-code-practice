package Java_Revise_Concepts.Session2;

import java.util.HashMap;

public class CheckAnagrams {
    public static void main(String[] args) {
       String str1 = "listen";
        String str2 = "silent";

//        Output: Anagrams

        boolean isAnagram=true;
        if (str1.length() != str2.length()) {
            isAnagram = false;
        }
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i< str1.length();i++){
            char c=str1.charAt(i);
            map.put(c,map.getOrDefault(c,0)+1);
        }
        for(char c:str2.toCharArray()){
            if(!map.containsKey(c) || map.get(c) == 0){
                isAnagram = false;
                break;
            }
            map.put(c, map.get(c) - 1);
        }
        System.out.println(isAnagram);

    }
}
