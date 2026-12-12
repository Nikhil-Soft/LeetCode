package com.example.binarysearch;

public class SearchInRotatedSortedArray {

    static class Solution {

        public int search(int[] nums, int target) {

            int left = 0;
            int right = nums.length - 1;

            while (left <= right) {

                int mid = left + (right - left) / 2;

                // Target found
                if (nums[mid] == target) {
                    return mid;
                }

                // Left half is sorted
                if (nums[left] <= nums[mid]) {

                    // Target is inside the sorted left half
                    if (nums[left] <= target && target < nums[mid]) {
                        right = mid - 1;
                    } else {
                        left = mid + 1;
                    }

                } else {

                    // Right half is sorted
                    if (nums[mid] < target && target <= nums[right]) {
                        left = mid + 1;
                    } else {
                        right = mid - 1;
                    }
                }
            }

            return -1;
        }
    }

    public static void main(String[] args) {

        int[] nums = {4, 5, 6, 7, 0, 1, 2};

        int target = 0;

        Solution solution = new Solution();
        int result = solution.search(nums, target);

        System.out.println("Target: " + target);
        System.out.println("Index: " + result);
    }
}