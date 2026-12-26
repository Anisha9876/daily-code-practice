package Java_Revise_Concepts.Session2;

public class RotateElement {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        //o/p {5,6,7,1,2,3,4}
        k = k % arr.length;
       reverse(arr,0,arr.length);
       reverse(arr,0,k);
       reverse(arr,k,arr.length);

        for(int i:arr){
            System.out.print(i+" ");
        }

        
    }
    public static void reverse(int[] arr,int s,int e){

        int left=s;
        int right=e-1;
        while(right>left){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }

    }
}
