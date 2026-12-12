package com.example.stack;
import java.util.*;

public class LargestRectangleinHistogram {

    static class Solution {

        public int largestRectangleArea(int[] heights) {

            Deque<Integer> stack = new ArrayDeque<>();
            int maxArea = 0;

            for (int i = 0; i <= heights.length; i++) {

                // Add a virtual height of 0 at the end
                int currentHeight = (i == heights.length)
                        ? 0
                        : heights[i];

                // Find bars that are taller than current bar
                while (!stack.isEmpty()
                        && currentHeight < heights[stack.peek()]) {

                    int height = heights[stack.pop()];

                    int width;

                    if (stack.isEmpty()) {
                        width = i;
                    } else {
                        width = i - stack.peek() - 1;
                    }

                    int area = height * width;

                    maxArea = Math.max(maxArea, area);
                }

                stack.push(i);
            }

            return maxArea;
        }
    }

    public static void main(String[] args) {

        // Input
        int[] heights = {2, 1, 5, 6, 2, 3};

        Solution solution = new Solution();
        int result = solution.largestRectangleArea(heights);

        // Print input
        System.out.println("Heights: " + Arrays.toString(heights));

        // Print result
        System.out.println("Largest Rectangle Area: " + result);
    }
}
