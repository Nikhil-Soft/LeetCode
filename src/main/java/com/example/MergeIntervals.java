package com.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {

    static class Solution {

        public int[][] merge(int[][] intervals) {

            // If input is empty
            if (intervals.length == 0) {
                return new int[0][];
            }

            // Sort intervals by starting value
            Arrays.sort(intervals, (a, b) ->
                    Integer.compare(a[0], b[0])
            );

            // Store merged intervals
            List<int[]> list = new ArrayList<>();

            // Add first interval
            list.add(intervals[0]);

            // Start from index 1
            for (int i = 1; i < intervals.length; i++) {

                int[] last = list.get(list.size() - 1);

                int[] current = intervals[i];

                // Check if intervals overlap
                if (last[1] >= current[0]) {

                    // Merge intervals
                    last[1] = Math.max(last[1], current[1]);

                } else {

                    // No overlap
                    list.add(current);
                }
            }

            // Convert List<int[]> to int[][]
            return list.toArray(new int[list.size()][]);
        }
    }

    public static void main(String[] args) {

        // Input
        int[][] intervals = {
                {1, 3},
                {2, 6},
                {8, 10},
                {15, 18}
        };

        // Create Solution object
        Solution solution = new Solution();

        // Call merge()
        int[][] result = solution.merge(intervals);

        // Print result
        System.out.println("Merged Intervals:");

        for (int[] interval : result) {

            System.out.println(
                    "[" + interval[0] + ", " + interval[1] + "]"
            );
        }
    }
}
