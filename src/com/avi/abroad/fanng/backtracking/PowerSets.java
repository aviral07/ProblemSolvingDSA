package com.avi.abroad.fanng.backtracking;

import java.util.ArrayList;
import java.util.List;

public class PowerSets {
    public static void main(String[] args) {
        int[] arr ={1,2,3};
        List<List<Integer>> result = new ArrayList<>();
        result = backTracking(arr, new ArrayList<>(),0,result);
        System.out.println(result);
    }
   public static  List<List<Integer>> backTracking(int[] input,List<Integer> list, int startIndex, List<List<Integer>> result){
       result.add(new ArrayList<>(list));
      for(int i = startIndex ;i< input.length;i++){

          list.add(input[i]);
          backTracking(input,list,i+1,result);
          list.remove(list.size()-1);
      }
     return result;
   }



}
