package Java_Revise_Concepts.Session1;

import java.util.Arrays;
import java.util.stream.IntStream;

public class TwoSum_pointer {
    public static void main(String[] args) {
        int[] array = {2, 16, 11, 15,7};
        int target = 9;

        int[][] pairs=new int[array.length][2];
        for(int i=0;i<array.length;i++){
            pairs[i][0]=array[i];
            pairs[i][1]=i;
        }
        //stores the position also
        Arrays.sort(pairs, (a, b) -> Integer.compare(a[0], b[0]));
        int left=0,right=array.length-1;
        int sum;
        while(right>=left){
            sum=0;
            sum=pairs[left][0]+pairs[right][0];
            if(sum==target){
                System.out.println(pairs[left][1]+" "+pairs[right][1]);
                break;
            }
            else if (sum>target) {
                right--;

            }
            else{
                left++;
            }

        }



    }
}
