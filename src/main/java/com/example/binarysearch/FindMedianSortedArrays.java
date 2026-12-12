package com.example.binarysearch;

public class FindMedianSortedArrays {

        static class Solution {

            public double findMedianSortedArrays(int[] nums1, int[] nums2) {

                // Always binary search on the smaller array
                if (nums1.length > nums2.length) {
                    return findMedianSortedArrays(nums2, nums1);
                }

                int m = nums1.length;
                int n = nums2.length;

                int left = 0;
                int right = m;

                int totalLeft = (m + n + 1) / 2;

                while (left <= right) {

                    int partitionA = left + (right - left) / 2;
                    int partitionB = totalLeft - partitionA;

                    int leftA = partitionA == 0
                            ? Integer.MIN_VALUE
                            : nums1[partitionA - 1];

                    int rightA = partitionA == m
                            ? Integer.MAX_VALUE
                            : nums1[partitionA];

                    int leftB = partitionB == 0
                            ? Integer.MIN_VALUE
                            : nums2[partitionB - 1];

                    int rightB = partitionB == n
                            ? Integer.MAX_VALUE
                            : nums2[partitionB];

                    // Correct partition
                    if (leftA <= rightB && leftB <= rightA) {

                        // Total length is even
                        if ((m + n) % 2 == 0) {

                            return (Math.max(leftA, leftB)
                                    + Math.min(rightA, rightB)) / 2.0;

                        } else {

                            // Total length is odd
                            return Math.max(leftA, leftB);
                        }
                    }

                    // partitionA is too far right
                    if (leftA > rightB) {
                        right = partitionA - 1;
                    }

                    // partitionA is too far left
                    else {
                        left = partitionA + 1;
                    }
                }

//                throw new IllegalArgumentException(
//                        "Input arrays are not sorted"
//                );

                return 0;
//                TC :- O(log(min(m,n)))
//                SC :- O(1);
            }
        }

        public static void main(String[] args) {

            int[] nums1 = {1, 3};
            int[] nums2 = {2};

            Solution solution = new Solution();
            double result = solution.findMedianSortedArrays(nums1, nums2);

            System.out.println("nums1: [1, 3]");
            System.out.println("nums2: [2]");
            System.out.println("Median: " + result);
        }
}
