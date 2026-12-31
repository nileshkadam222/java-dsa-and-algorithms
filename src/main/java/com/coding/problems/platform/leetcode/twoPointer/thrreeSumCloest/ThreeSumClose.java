package com.coding.problems.platform.leetcode.twoPointer.thrreeSumCloest;

import java.util.Arrays;

// a[i] + a[left] + a[right] = target
public class ThreeSumClose {
    public int threeSumClosest(int[] nums, int target) {
        int result = nums[0] + nums[1] + nums[2];
        int minDiff= Integer.MAX_VALUE;
        Arrays.sort(nums);

        for (int i=0; i< nums.length -2; i++){
            int left = i+1;
            int right = nums.length - 1;

            while(left < right){
                int sum = nums[i] + nums[left] + nums[right];
                int diff = Math.abs(sum - target);
                if(diff < minDiff){
                    minDiff = diff;
                    result = sum;
                }

                if(sum == target){
                    return sum;
                }else if(sum < target){
                    left++;
                }else {
                    right --;
                }

            }
        }
        return result;
    }

    public static void main(String[] args) {
        ThreeSumClose threeSumClose = new ThreeSumClose();
        int[] input = {-1,2,1,-4};
        int target = 1;

        int[] input1 = {0,0,0};
        int target1 = 1;

        System.out.println(threeSumClose.threeSumClosest(input, target));
        System.out.println(threeSumClose.threeSumClosest(input1, target1));
    }
}
