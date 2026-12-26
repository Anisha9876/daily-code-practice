package Java_Revise_Concepts.Session2;

public class MoveAllZeros_opt {
    public static void main(String[] args) {
        int[] arr = {1, 1, 0, 3, 12};
        int left=0,right=0;
        while(right>=left && right<arr.length){
            if(arr[right]!=0){
                int temp=arr[right];
                arr[right]=arr[left];
                arr[left]=temp;
                left++;


            }

                right++;

        }
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
}
