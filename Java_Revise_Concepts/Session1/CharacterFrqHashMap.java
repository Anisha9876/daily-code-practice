package Java_Revise_Concepts.Session1;

import java.util.HashMap;

public class CharacterFrqHashMap {
    public static void main(String[] args) {
        HashMap<Character, Integer>map=new HashMap<>();
        String str="Perpendicular";
        str=str.toLowerCase();
        for(int i=0;i<str.length();i++){
            char c=str.charAt(i);
            map.put(c,map.getOrDefault(c,0)+1);
        }
        for(Character key:map.keySet()){
            System.out.println(key+" "+map.get(key));
        }
    }
}
