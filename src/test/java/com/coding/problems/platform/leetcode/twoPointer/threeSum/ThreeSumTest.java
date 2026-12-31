package com.coding.problems.platform.leetcode.twoPointer.threeSum;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ThreeSumTest {

    @Test
    void findsUniqueTripletsThatSumToZero() {
        ThreeSum threeSum = new ThreeSum();

        assertEquals(
                List.of(List.of(-1, -1, 2), List.of(-1, 0, 1)),
                threeSum.threeSum(new int[]{-1, 0, 1, 2, -1, -4})
        );
    }

    @Test
    void skipsDuplicateTriplets() {
        ThreeSum threeSum = new ThreeSum();

        assertEquals(List.of(List.of(0, 0, 0)), threeSum.threeSum(new int[]{0, 0, 0, 0}));
    }
}
