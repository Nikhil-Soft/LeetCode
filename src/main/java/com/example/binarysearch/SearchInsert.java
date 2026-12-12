package com.example.binarysearch;

public class SearchInsert {

    static class Solution {

        public int searchInsert(int[] nums, int target) {

            int left = 0;
            int right = nums.length - 1;

            while (left <= right) {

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

            return left;
        }
    }

    public static void main(String[] args) {

        int[] nums = {1, 3, 5, 6};
        int target = 5;

        Solution solution = new Solution();
        int result = solution.searchInsert(nums, target);

        System.out.println("Array: [1, 3, 5, 6]");
        System.out.println("Target: " + target);
        System.out.println("Insert Position: " + result);
    }
}