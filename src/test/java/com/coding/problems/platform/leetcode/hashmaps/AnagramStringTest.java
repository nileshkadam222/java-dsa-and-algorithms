package com.coding.problems.platform.leetcode.hashmaps;

import com.coding.problems.platform.leetcode.hashmaps.AnagramString;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AnagramStringTest {

    @Test
    void recognizesAnagrams() {
        assertTrue(AnagramString.isAnagram("anagram", "nagaram"));
    }

    @Test
    void rejectsDifferentStrings() {
        assertFalse(AnagramString.isAnagram("rat", "car"));
        assertFalse(AnagramString.isAnagram("a", "aa"));
    }
}
