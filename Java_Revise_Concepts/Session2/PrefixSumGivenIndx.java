package Java_Revise_Concepts.Session2;

public class PrefixSumGivenIndx {
    public static void main(String[] args) {
        int[] arr = {2, 4, 1, 5, 3};
        int[] prefix=new int[arr.length];

        int L = 1;
        int R = 3;

        prefix[L]=arr[L];
        for(int i=1;i<arr.length;i++){
            prefix[i]=prefix[i-1]+arr[i];
        }
       if(L==0){
           System.out.println(prefix[R]);
       }
       else{
           System.out.println(prefix[R]-prefix[L-1]);
       }

    }
}
