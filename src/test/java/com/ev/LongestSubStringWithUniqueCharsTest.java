package com.ev;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestSubStringWithUniqueCharsTest {

    @Test
    void testCase1() {
        assertEquals(3, LongestSubStringWithUniqueChars.lengthOfLongestSubstring("dvdf"));
    }
    @Test
    void testCase2() {
        assertEquals(3, LongestSubStringWithUniqueChars.lengthOfLongestSubstring("pwwkew"));
    }
    @Test
    void testCase3() {
        assertEquals(1, LongestSubStringWithUniqueChars.lengthOfLongestSubstring("bbbbb"));
    }
    @Test
    void testCase4() {
        assertEquals(3, LongestSubStringWithUniqueChars.lengthOfLongestSubstring("abcabcbb"));
    }

}