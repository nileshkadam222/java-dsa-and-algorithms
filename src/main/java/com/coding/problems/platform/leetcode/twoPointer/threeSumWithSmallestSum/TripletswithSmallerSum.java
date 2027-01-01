package com.coding.problems.platform.leetcode.twoPointer.threeSumWithSmallestSum;

import java.util.Arrays;

public class TripletswithSmallerSum {
    int countTriplets(int sum, int arr[]) {
        int result = 0;
        int num = arr.length;

        // sort the array
        Arrays.sort(arr);
        for (int i = 0; i < num - 2; i++) {
            int left = i + 1;
            int right = num - 1;

            while (left < right) {
                int tripSum = arr[i] + arr[left] + arr[right];

                if (tripSum >= sum) {
                    right--;
                } else {
                    result = result + (right - left);
                    left++;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        TripletswithSmallerSum tripletswithSmallerSum = new TripletswithSmallerSum();
        int[] input1 = {-2, 0, 1, 3};
        int target1 = 2;
        System.out.println("Ans with input 1: " + tripletswithSmallerSum.countTriplets(target1, input1));

        int[] input2 = {5, 1, 3, 4, 7};
        int target2 = 12;
        System.out.println("Ans with input 2: " + tripletswithSmallerSum.countTriplets(target2, input2));
    }
}
