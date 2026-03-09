package com.ev;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongSeqTest {

    @Test
    void scenario1() {
        String input = "9876543";
        assertEquals("9876543", LongSeq.longestContSeq(input));
    }

    @Test
    void scenario2() {
        String input = "123579";
        assertEquals("123", LongSeq.longestContSeq(input));
    }

    @Test
    void scenario3() {
        String input = "91234";
        assertEquals("1234", LongSeq.longestContSeq(input));
    }

}