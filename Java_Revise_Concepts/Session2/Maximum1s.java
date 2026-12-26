package Java_Revise_Concepts.Session2;

public class Maximum1s {
    public static void main(String[] args) {
        int[] arr = {1, 1, 0, 1, 1, 1, 0, 1,1,1,1};
        int count=0;
        int left=0,maxCount=0;
        while(left<arr.length){

            if(arr[left]==1){
                count++;
                maxCount=Math.max(maxCount,count);
            }
            else{
                count=0;

            }
            left++;
        }
        System.out.println(maxCount);
    }
}
