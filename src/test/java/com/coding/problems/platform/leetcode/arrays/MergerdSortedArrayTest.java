package com.coding.problems.platform.leetcode.arrays;

import com.coding.problems.platform.leetcode.arrays.MergerdSortedArray;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class MergerdSortedArrayTest {

    @Test
    void mergesSortedArrays() {
        assertArrayEquals(
            new int[]{3, 4, 7, 8, 11},
            MergerdSortedArray.mergedSortedArray(new int[]{3, 7}, new int[]{4, 8, 11})
        );
    }

    @Test
    void handlesEmptyArray() {
        assertArrayEquals(new int[]{1, 2}, MergerdSortedArray.mergedSortedArray(new int[]{}, new int[]{1, 2}));
    }
}
