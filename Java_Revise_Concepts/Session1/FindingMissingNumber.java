package Java_Revise_Concepts.Session1;

public class FindingMissingNumber {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 6};
        int num;
        int sum=0;

        for(int i:arr){
            sum=sum+i;

        }
        int n=arr.length+1;
        int expect=n*(n+1)/2;

        System.out.println("missing number = "+ (expect-sum));

    }
}
