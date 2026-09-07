package com.avi.abroad.fanng.graph;

import java.util.Arrays;

public class NumberOfProvincesDFS {
   private static void dfsHelper(int[][] isConnected,Boolean[] isVis, int curr , int n){
      for (int i=0;i<n;i++){

          if(isConnected[curr][i]== 1 && !isVis[i]){
              isVis[i]=true;
              dfsHelper(isConnected,isVis,i,n);
          }
      }

   }
    public static int findProvinces(int[][] isConnected){

        int n = isConnected.length;
        Boolean[] isVis = new Boolean[n];

        Arrays.fill(isVis, false);
        int count =0;
        for(int i =0 ;i<n;i++){

            if(!isVis[i]){
                count++;
                dfsHelper(isConnected,isVis,i,n);
            }
        }
        return count;
    }

    public static void main(String[] args) {
    int[][] isConnected ={{1,1,0},{1,1,0},{0,0,1}};

    int result = findProvinces(isConnected);
    System.out.println(result);
    }
}
