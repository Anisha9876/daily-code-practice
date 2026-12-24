package Java_Revise_Concepts.Session1;

import java.util.HashMap;

public class FirstRepeatingChar {
    public static void main(String[] args) {
        String str="programming";
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<str.length();i++){
            char c=str.charAt(i);
            map.put(c,map.getOrDefault(c,0)+1);

        }
        for(int i=0;i<str.length();i++)
        {
            char c=str.charAt(i);
            if(map.get(c)>1){
                System.out.println(c);
                break;
            }
        }
    }
}
