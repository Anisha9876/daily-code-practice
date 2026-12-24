package Java_Revise_Concepts.Session1;

public class SecondLargestEle {
    public static void main(String[] args) {
        int[] arr={12,23,1,45,23,100};
        int max=Integer.MIN_VALUE;
        int sd=Integer.MIN_VALUE;;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                sd=max;
                max=arr[i];

            }
            else if(arr[i]<max && arr[i]>sd){
                sd=arr[i];
            }
        }
        System.out.println(sd);
    }
}
