package com.coding.problems.platform.leetcode.twoPointer.dutchNationalFlag;

import java.util.Arrays;

public class DutchNationalFlag {

    public void sortColors(int[] nums) {
        int low = 0;
        int high = nums.length - 1;
        int mid = 0;

        while (mid <= high) {
            if (nums[mid] == 0) {
                // swap mid and low
                int temp = nums[mid];
                nums[mid] = nums[low];
                nums[low] = temp;

                mid++;
                low++;
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }

    }

    public static void main(String[] args) {
        int[] input = {2, 0, 2, 1, 1, 0};
        DutchNationalFlag dutchNationalFlag = new DutchNationalFlag();
        dutchNationalFlag.sortColors(input);
        System.out.println(Arrays.toString(input));
        Arrays.stream(input).forEach(System.out::println);
    }
}
