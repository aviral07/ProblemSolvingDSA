package com.avi.abroad.fanng.backtracking;

import java.util.ArrayList;
import java.util.List;

public class FindSubsequence {

    public static void main(String[] args) {
        String s ="abc";
        List<String> res= new ArrayList<>();
        subsequence(s,res);
        for(String str:res){
            System.out.println(str);
        }
    }

    public static void subsequence(String s, List<String> res){
        helper(s , 0, s.length(),"", res);
    }
    public static void helper(String s , int ind,int n , String curr,List<String> res){

        if(ind == n){
            res.add(curr);
            return;
        }
        helper(s,ind+1,n,curr+s.charAt(ind),res);

        helper(s,ind+1,n,curr,res);
    }

}
