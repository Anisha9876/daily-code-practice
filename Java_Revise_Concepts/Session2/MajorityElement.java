package Java_Revise_Concepts.Session2;

public class MajorityElement {
    public static void main(String[] args) {
        //Boyer–Moore Voting Algorithm.
        int[] arr = {2, 2, 1, 1, 1,1,1, 2, 2};

        int count=1;
        int current=arr[0];

        for(int i=1;i<arr.length;i++){
            if(count==0){
                current=arr[i];
                count=1;
            }
            else if(current==arr[i]){
                count++;
            }
            else {
                count--;
            }

        }
        System.out.println(current);

    }
}
