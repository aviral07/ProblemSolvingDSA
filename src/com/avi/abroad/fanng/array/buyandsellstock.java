package com.avi.abroad.fanng.array;

public class buyandsellstock {
    public static void main(String[] args) {
        int[] stockPrice = new int[]{7,1,5,3,6,4};
        int maxProfit = findMaxProfit(stockPrice);
   System.out.println(maxProfit);

    }

    public static int findMaxProfit(int[] stockprice){
        int maxProfit = 0;
        int minvalue=stockprice[0];
        for(int i=1 ; i<stockprice.length;i++){
           if(stockprice[i] - minvalue> maxProfit){
               maxProfit = stockprice[i]-minvalue;
           }
           if(stockprice[i]< minvalue){
               minvalue = stockprice[i];
           }
        }
        return maxProfit;
    }
}
