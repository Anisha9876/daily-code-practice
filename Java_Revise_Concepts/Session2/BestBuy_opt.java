package Java_Revise_Concepts.Session2;

public class BestBuy_opt {
    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4,10};
        int min=prices[0];
        int diff,profit=0;
        for(int i=1;i<prices.length;i++){
            if(min>prices[i]){
                min=prices[i];
            }
            diff=prices[i]-min;
            profit=Math.max(diff,profit);
        }

        System.out.println(profit);

    }
}
