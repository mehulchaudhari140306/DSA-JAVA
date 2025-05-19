public class buyandsellstock {
    public static void profitstock(int prices[]){
        int buyprice=Integer.MAX_VALUE;
        int maxprofit=0;

        for (int i = 0; i < prices.length; i++) {

            if(buyprice<prices[i]){//profit
                int profit=prices[i]-buyprice;//current profit
                maxprofit=Math.max(profit, maxprofit);
            }
            else{
                buyprice=prices[i];
            }
            
        }

        System.out.println(maxprofit);

    }
    public static void main(String[] args) {
        int prices[]={7,1,5,3,6,4};
        profitstock(prices);
    }
}
