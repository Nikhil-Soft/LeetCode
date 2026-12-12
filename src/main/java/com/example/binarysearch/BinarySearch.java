package com.example.binarysearch;

public class BinarySearch {

    static class Solution {

        public int search(int[] nums, int target) {

            if (nums.length == 0) {
                return -1;
            }

            int left = 0;
            int right = nums.length - 1;

            while (left <= right) {

//                  mid = 0 + (6 - 0) / 2 = 3
                int mid = left + (right - left) / 2;

                if (nums[mid] == target) {
                    return mid;
                }

                if (nums[mid] < target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

            return -1;
        }
    }

    public static void main(String[] args) {

        int[] nums = {-1, 0, 3, 5, 9, 12};
        int target = 9;

        Solution solution = new Solution();
        int result = solution.search(nums, target);

        System.out.println("Target: " + target);
        System.out.println("Index: " + result);
    }
}