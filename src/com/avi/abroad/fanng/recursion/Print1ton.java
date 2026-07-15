package com.avi.abroad.fanng.recursion;

public class Print1ton {

    public static void main(String[] args) {
        int n = 20;

        printMethod(n);
    }
    private static void printMethod(int n){

        if(n == 1 )
            return ;
        System.out.println(n);
        printMethod(n-1);
    }

}
