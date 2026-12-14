package com.coding.problems.platform.leetcode.arrays;


 /* input = [-4,-1,0,3,10]
    arr1= [-4, -1]   arr2 = [0,3,10]
    squar of array
    arr1= [16, 1] arr2 = [0,9, 100]

*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class SquaresOfSortedArray {

         public int[] sortedSquares(int[] nums) {
             List<Integer> neg = new ArrayList<>();
             List<Integer> pos = new ArrayList<>();

             for (int num : nums) {
                 if (num < 0) {
                     neg.add(num);
                 } else {
                     pos.add(num);
                 }
             }

             // add all positive in result if no neg
             if(neg.isEmpty()){
                 return pos.stream().map(m-> m * m).mapToInt(Integer::intValue).toArray();
             }
             //add all neg in result if no pos
             if(pos.isEmpty()){
                 List<Integer> collect = neg.stream().map(m -> m * m).collect(Collectors.toList());
                 Collections.reverse(collect);
                 return collect.stream().mapToInt(Integer::intValue).toArray();
             }
             // megre 2 sorted array
             pos.replaceAll(integer -> integer * integer);

             neg.replaceAll(integer -> integer * integer);
             Collections.reverse(neg);

             int np = 0 ,pp = 0;
             int n = neg.size();
             int p = pos.size();
             int[] res = new int[n+p];
             int rp = 0;
             while(np < n && pp < p){
                 if(neg.get(np) <= pos.get(pp)){
                     res[rp] = neg.get(np);
                     rp++;
                     np++;
                 }else{
                     res[rp] = pos.get(pp);
                     rp++;
                     pp++;
                 }
             }

             while(np < n){
                 res[rp] = neg.get(np);
                 rp++;
                 np++;
             }

             while (pp < p){
                 res[rp] = pos.get(pp);
                 rp++;
                 pp++;
             }
             return res;
         }

     public static void main(String[] args) {
             int[] input = {-4,-1,0,3,10};
             SquaresOfSortedArray obj = new SquaresOfSortedArray();
         System.out.println(Arrays.toString(obj.sortedSquares(input)));
     }
}
