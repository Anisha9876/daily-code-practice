package Java_Revise_Concepts.Session1;

public class MaxSubArr {
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int sum=arr[0],maxSum=Integer.MIN_VALUE;
        for(int i=1;i<arr.length;i++){
            sum=Math.max(arr[i],sum+arr[i]);
            maxSum=Math.max(maxSum,sum);
        }
        System.out.println(maxSum);
    }
}
