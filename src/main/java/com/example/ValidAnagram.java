package com.example;

public class ValidAnagram {

    static class Solution {

        public boolean isAnagram(String s, String t) {

            if (s.length() != t.length()) {
                return false;
            }

            int[] count = new int[26];

            for (int i = 0; i < s.length(); i++) {
                count[s.charAt(i) - 'a']++;
                count[t.charAt(i) - 'a']--;
            }

            for (int value : count) {
                if (value != 0) {
                    return false;
                }
            }

            return true;
        }
    }

//    static class Solution {
//        public boolean isAnagram(String s, String t) {
//            if(s.length() != t.length()){
//                return false;
//            }
//            char[] sArray = s.toCharArray();
//            char[] tArray = t.toCharArray();
//            java.util.Arrays.sort(sArray);
//            java.util.Arrays.sort(tArray);
//            return java.util.Arrays.equals(sArray,tArray);
//
//        }
//    }

    public static void main(String[] args) {

        String s = "anagram";
        String t = "nagaram";

        Solution solution = new Solution();

        boolean result = solution.isAnagram(s, t);

        System.out.println("String 1: " + s);
        System.out.println("String 2: " + t);
        System.out.println("Is Anagram: " + result);
    }
}