package com.avi.abroad.fanng.recursion;

public class SumofArray {

    public static void main(String[] args) {
        int[] nums = {1,2,5,10,7,15};
    //System.out.println(arraySum(nums.length-1,nums));
    System.out.println(arraySumOddNumbers(nums.length-1,nums));
    }

    public static int arraySum(int num , int[] nums ){
        if(num ==0)
            return nums[num];
      return nums[num] + arraySum(num-1,nums);
    }

    public static int arraySumOddNumbers(int num ,int[] nums){
        if(num < 0)
            return 0;
       if(nums[num]%2 != 0 )
           return nums[num] +arraySumOddNumbers(num-1,nums);
       else
           return arraySumOddNumbers(num-1,nums);
    }
}
