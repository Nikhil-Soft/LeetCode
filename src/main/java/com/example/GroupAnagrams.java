package com.example;

import java.util.*;

public class GroupAnagrams {

    static class Solution {

        public List<List<String>> groupAnagrams(String[] strs) {

            Map<String, List<String>> map = new HashMap<>();

            for (String s : strs) {

                int[] count = new int[26];

                for (char c : s.toCharArray()) {
                    count[c - 'a']++;
                }

                StringBuilder key = new StringBuilder();

                for (int i = 0; i < 26; i++) {
//                    #1#11
                    key.append('#').append(count[i]);
                }

                map.computeIfAbsent(
                        key.toString(),
                        k -> new ArrayList<>()
                ).add(s);
            }
//          O(n × k)
            return new ArrayList<>(map.values());
        }
    }

//    static class Solution {
//        public List<List<String>> groupAnagrams(String[] strs) {
//            Map<String, List<String>> map = new HashMap<>();
//
//            for (String s : strs) {
//                char[] chars = s.toCharArray();
//                Arrays.sort(chars);
//
//                String key = new String(chars);
//
//                map.putIfAbsent(key, new ArrayList<>());
//                map.get(key).add(s);
//            }
//            O(n × k log k)
//            return new ArrayList<>(map.values());
//        }
//    }

    public static void main(String[] args) {

        // Input
        String[] strs = {
                "eat",
                "tea",
                "tan",
                "ate",
                "nat",
                "bat"
        };

        // Create Solution object
        Solution solution = new Solution();

        // Call groupAnagrams()
        List<List<String>> result = solution.groupAnagrams(strs);

        // Print result
        System.out.println("Grouped Anagrams:");

        for (List<String> group : result) {
            System.out.println(group);
        }
    }
}

//map.computeIfAbsent(
//        key.toString(),
//k -> new ArrayList<>()
//        ).add(s);

//Same
//
//String keyString = key.toString();
//
//if (!map.containsKey(keyString)) {
//        map.put(keyString, new ArrayList<>());
//        }
//
//map.get(keyString).add(str);