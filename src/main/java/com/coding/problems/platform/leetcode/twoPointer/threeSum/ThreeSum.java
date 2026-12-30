package com.coding.problems.platform.leetcode.twoPointer.threeSum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        // sort the arrry so we can apply 2 pointer
        Arrays.sort(nums);

        List<List<Integer>> result = new ArrayList<>();
        for(int i=0; i< nums.length-2; i++){
            if(i > 0 && nums[i] == nums[i-1]) {
                continue;
            }
            int left = i+1;
            int right= nums.length -1;
            int target = -1 * nums[i];

            while (left < right){
                int sum = nums[left]+ nums[right];
                if(sum == target){
                    result.add(List.of(nums[i], nums[left], nums[right]));
                   left++;
                   right--;

                   // handle duplicate
                    while (left < right && nums[left] == nums[left-1]){
                        left++;
                    }
                    while (left < right && nums[right] == nums[right + 1]){
                        right--;
                    }
                }else if(sum < target){
                    left ++;
                }else {
                    right--;
                }
            }

        }
        return result;
    }

    public static void main(String[] args) {
        ThreeSum three = new ThreeSum();
       int[] nums = {-1,0,1,2,-1,-4};
       int[] nums2 = {0,1,1};
       int[] nums3 = {0,0,0};
        System.out.println(three.threeSum(nums));
        System.out.println(three.threeSum(nums2));
        System.out.println(three.threeSum(nums3));
    }
}
