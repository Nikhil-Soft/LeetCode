package com.example.twopointers;

import java.util.*;

public class ThreeSum {

    static class Solution {

        public List<List<Integer>> threeSum(int[] nums) {

            Arrays.sort(nums);

            List<List<Integer>> list = new ArrayList<>();

            for (int i = 0; i < nums.length - 2; i++) {

                // Since array is sorted, no possible triplet
                // if nums[i] is greater than 0
                if (nums[i] > 0) {
                    break;
                }

                // Skip duplicate first values
                if (i > 0 && nums[i] == nums[i - 1]) {
                    continue;
                }

                int l = i + 1;
                int r = nums.length - 1;

                while (l < r) {

                    int sum = nums[i] + nums[l] + nums[r];

                    if (sum == 0) {

                        list.add(List.of(nums[i], nums[l], nums[r]));

                        l++;
                        r--;

                        // Skip duplicate left values
                        while (l < r && nums[l] == nums[l - 1]) {
                            l++;
                        }

                        // Skip duplicate right values
                        while (l < r && nums[r] == nums[r + 1]) {
                            r--;
                        }

                    } else if (sum < 0) {
                        l++;

                    } else {
                        r--;
                    }
                }
            }

            return list;
        }
    }

    public static void main(String[] args) {

        // Input
        int[] nums = {-1, 0, 1, 2, -1, -4};

        Solution solution = new Solution();
        List<List<Integer>> result = solution.threeSum(nums);

        System.out.println("Input: " + Arrays.toString(nums));
        System.out.println("Triplets:");

        for (List<Integer> triplet : result) {
            System.out.println(triplet);
        }
    }
}
