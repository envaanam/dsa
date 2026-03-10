package com.ev;

import java.util.*;

public class LongestSubStringWithUniqueChars {

    public static int lengthOfLongestSubstring(String s) {
        int l = s.length();
        if (l == 0) {
            return 0;
        }
        String longestSoFar = String.valueOf(s.charAt(0));
        String current = longestSoFar;
        Map<String, Integer> history = new HashMap();
        history.put(current, 0);
        int i = 1;
        StringBuilder currentBuilder = new StringBuilder(current);
        while (i < l) {
            String p = String.valueOf(s.charAt(i));
            if (history.containsKey(p)) {
                int index = currentBuilder.indexOf(p);
                // check the longestSoFar length and the current one "current"
                if (current.length() > longestSoFar.length()) {
                    longestSoFar = currentBuilder.toString();
                }
                // remove all from the start till the matching chars from the hashmap
                for (int j = 0; j <= index; j++) {
                    history.remove(String.valueOf(currentBuilder.charAt(j)));
                }
                // Fix the current
                current = currentBuilder.substring(index + 1);
                currentBuilder = new StringBuilder(current).append(p);
            } else {
                // keep appending
                currentBuilder.append(p);
            }
            history.put(p, i);
            i++;
        }
        if (longestSoFar.length() < currentBuilder.length()) {
            longestSoFar = currentBuilder.toString();
        }
        return longestSoFar.length();
    }
}
