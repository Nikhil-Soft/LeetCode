package com.example;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;


public class LengthOfLongestSubstringWithoutReaptingCharacters {

    public int lengthOfLongestSubstring(String s) {

        Map<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            char current = s.charAt(right);

            if (map.containsKey(current)) {
                left = Math.max(left, map.get(current) + 1);
            }

            map.put(current, right);

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {

        String s = "abcabcbb";

        LengthOfLongestSubstringWithoutReaptingCharacters solution = new LengthOfLongestSubstringWithoutReaptingCharacters();

        int result = solution.lengthOfLongestSubstring(s);

        // Print result
        System.out.println("Input: " + s);
        System.out.println("Longest substring length: " + result);
    }

//    public int lengthOfLongestSubstring(String s) {
//        int[] lastSeen = new int[128];
//        Arrays.fill(lastSeen, -1);
//
//        int start = 0;
//        int maxLen = 0;
//
//        for (int end = 0; end < s.length(); end++) {
//
//            char c = s.charAt(end);
//
//            if (lastSeen[c] >= start) {
//                start = lastSeen[c] + 1;
//            }
//
//            lastSeen[c] = end;
//
//            maxLen = Math.max(maxLen, end - start + 1);
//        }
//
//        return maxLen;
//    }
//
}