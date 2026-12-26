package Java_Revise_Concepts.Session2;

public class BestBuy_brut {
    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4,10};
        int buyInd=0,sellInd=1;
        int diff,maxDiff=0;
        while(buyInd<sellInd && sellInd<prices.length){


            if(prices[sellInd]>prices[buyInd]){
                diff=prices[sellInd]-prices[buyInd];
                maxDiff=Math.max(maxDiff,diff);

            }


            if(sellInd==prices.length-1){
                sellInd=buyInd+1;
                buyInd++;
            }
            sellInd++;

        }

        System.out.println(maxDiff);
    }
}
