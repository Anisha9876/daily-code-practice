package Java_Revise_Concepts.Session1;

public class CheckPalindrome_2 {
    public static void main(String[] args) {
        String str="madam";
        str=str.toLowerCase();

        char[] arr=str.toCharArray();

        for(int i=0;i<arr.length/2;i++){
            int n=arr.length-i-1;
            char temp=arr[i];
            arr[i]=arr[n];
            arr[n]=temp;
        }
        String rev = new String(arr);
        if(rev.equals(str)){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not palindrome");
        }
    }
}
