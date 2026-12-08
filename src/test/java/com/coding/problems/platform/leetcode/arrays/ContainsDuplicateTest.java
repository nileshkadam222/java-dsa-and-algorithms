package com.coding.problems.platform.leetcode.arrays;

import com.coding.problems.platform.leetcode.arrays.ContainsDuplicate;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ContainsDuplicateTest {

    @Test
    void detectsDuplicates() {
        assertTrue(ContainsDuplicate.containsDuplicate(new int[]{1, 2, 3, 1}));
    }

    @Test
    void handlesEmptyAndDistinctArrays() {
        assertFalse(ContainsDuplicate.containsDuplicate(new int[]{}));
        assertFalse(ContainsDuplicate.containsDuplicate(new int[]{1, 2, 3, 4}));
    }
}
