package com.example.tree;

public class PathSum {

    // Binary Tree Node
    static class TreeNode {

        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
            this.left = null;
            this.right = null;
        }
    }

    // Solution
    static class Solution {

        public boolean hasPathSum(TreeNode root, int targetSum) {

            if (root == null) {
                return false;
            }

            // Subtract current node's value
            targetSum -= root.val;

            // Check if current node is a leaf
            if (root.left == null && root.right == null) {
                return targetSum == 0;
            }

            // Search left or right
            return hasPathSum(root.left, targetSum)
                    || hasPathSum(root.right, targetSum);
        }
    }

    public static void main(String[] args) {

    /*
                5
               / \
              4   8
             /   / \
            11  13  4
           /  \      \
          7    2      1

    Path:
    5 -> 4 -> 11 -> 2

    Sum:
    5 + 4 + 11 + 2 = 22

    targetSum = 22
    Answer = true
    */

        // Create root
        TreeNode root = new TreeNode(5);

        // Level 1
        root.left = new TreeNode(4);
        root.right = new TreeNode(8);

        // Level 2
        root.left.left = new TreeNode(11);

        root.right.left = new TreeNode(13);
        root.right.right = new TreeNode(4);

        // Level 3
        root.left.left.left = new TreeNode(7);
        root.left.left.right = new TreeNode(2);

        root.right.right.right = new TreeNode(1);

        // Target sum
        int targetSum = 22;

        // Create Solution object
        Solution solution = new Solution();

        // Call hasPathSum()
        boolean result = solution.hasPathSum(root, targetSum);

        // Print result
        System.out.println("Target Sum: " + targetSum);
        System.out.println("Has Path Sum: " + result);
    }
}
