package Java_Revise_Concepts.Session1;

public class MaxSubArr_Kadanes {
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int maxSum=Integer.MIN_VALUE;
        int current=arr[0];
        for(int i=1;i<arr.length;i++){
            current=Math.max(arr[i],arr[i]+current);
            maxSum=Math.max(current,maxSum);
        }


        System.out.println(maxSum);
    }
}
