package Java_Revise_Concepts.Session1;

public class CheckPalindrome {
    public static void main(String[] args) {
        String str="madam";
        str=str.toLowerCase();
        String rev="";
        StringBuilder sb=new StringBuilder(str);
        rev=sb.reverse().toString();
        if(str.equals(rev)){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not palindrome");
        }
    }
}
