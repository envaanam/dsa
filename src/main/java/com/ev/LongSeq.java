/**
 *  CopyRight!!
 */
package com.ev;

/**
 * Given a string of digits, return the longest substring where the difference
 * between any two adjacent digits is 1.
 *
 * Example:
 * Input: "9876543"
 * Output: "9876543" (each adjacent digit differs by 1)
 *
 * Input: "123579"
 * Output: "123" (only this part has adjacent digits differing by 1)
 *
 * Input: "91234"
 * Output: "1234" (9->1 difference is not 1, so excluded)
 *
 * Input: "91231234567811"
 * Output: "12345678"
 */

public class LongSeq {

    static String longestContSeq(String text) {

        char currentChar = text.charAt(0);
        String tempSeq = currentChar + "";
        String longSeqSoFar = tempSeq;
        int i = 1;
        final int length = text.length();
        while(i < length) {
            char nextChar = text.charAt(i);
            if(isDiffByOne(currentChar, nextChar)) {
                longSeqSoFar = longSeqSoFar + nextChar;
            } else {
                if(longSeqSoFar.length() > tempSeq.length()) {
                    tempSeq = longSeqSoFar;
                }
                longSeqSoFar = String.valueOf(nextChar);
            }
            currentChar = nextChar;

            i++;
        }
        if(longSeqSoFar.length() > tempSeq.length()) {
            return longSeqSoFar;
        } else {
            return tempSeq;
        }
    }
    private static boolean isDiffByOne(char first, char second) {
        if(Math.abs(((int)first) - ((int)second)) == 1) {
            return true;
        }
        return false;
    }
}
