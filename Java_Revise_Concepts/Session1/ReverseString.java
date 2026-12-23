package Java_Revise_Concepts.Session1;

public class ReverseString {
    public static void main(String[] args) {
        String str="Anisha";
        String rev="";
        str=str.toUpperCase();
        char[] arr=str.toCharArray();
        for(int i=0;i<arr.length/2;i++){
            int n=arr.length-i-1;
            char temp=arr[n];
            arr[n]=arr[i];
            arr[i]=temp;
        }
        System.out.println(new String(arr));
//        for(char c:arr){
//            rev=rev+c;
//        }
//        System.out.println(rev);
    }
}
