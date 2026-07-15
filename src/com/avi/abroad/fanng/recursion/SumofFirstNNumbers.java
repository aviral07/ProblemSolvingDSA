package com.avi.abroad.fanng.recursion;

public class SumofFirstNNumbers {


    public static void main(String[] args) {
        int n = 100;

       int result= sumOfNaturalNumbers(n);
    System.out.print(result);

    }

    public static int sumOfNaturalNumbers(int n){
        int sum = 0 ;
        if(n ==1)
            return 1;
        sum = n +sumOfNaturalNumbers(n-1);
        return sum;
    }

}
