package Java_Revise_Concepts.Session2;

public class PrefixSum {
    public static void main(String[] args) {
        int[] arr = {2, 4, 1, 5, 3};
        //p= {2,6,7,12,15}
        int[] prefix= new int[arr.length];
        prefix[0]=arr[0];
        for(int i =1;i<arr.length;i++){
            prefix[i]=prefix[i-1]+arr[i];
        }
        for(int i:prefix){
            System.out.print(i+" ");
        }

    }
}
