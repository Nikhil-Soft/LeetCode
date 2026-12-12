package com.example.stack;

import java.util.*;

public class DailyTemperatures {

    static class Solution {

        public int[] dailyTemperatures(int[] temperatures) {

            int n = temperatures.length;
            int[] answer = new int[n];

            Deque<Integer> stack = new ArrayDeque<>();

            for (int i = 0; i < n; i++) {

                // Current temperature is warmer
                // than temperatures at stack top
                while (!stack.isEmpty()
                        && temperatures[i] > temperatures[stack.peek()]) {

                    int previousDay = stack.pop();
                    answer[previousDay] = i - previousDay;
                }

                // Store current day's index
                stack.push(i);
            }

            return answer;
        }
    }

    public static void main(String[] args) {

        // Input
        int[] temperatures = {
                73, 74, 75, 71, 69, 72, 76, 73
        };

        Solution solution = new Solution();
        int[] result = solution.dailyTemperatures(temperatures);

        // Print input
        System.out.println("Temperatures:");
        System.out.println(Arrays.toString(temperatures));

        // Print result
        System.out.println("Answer:");
        System.out.println(Arrays.toString(result));
    }
}
