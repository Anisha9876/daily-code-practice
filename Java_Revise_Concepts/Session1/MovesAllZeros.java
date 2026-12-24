package Java_Revise_Concepts.Session1;

public class MovesAllZeros {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};
        int i=0;
        int j=0;

        while(j<arr.length){

            if(arr[j]!=0){
                int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
                i++;

            }
            j++;
        }
        for(int k:arr){
            System.out.print(k+" ");
        }

    }
}
