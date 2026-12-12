package com.example.tree;

import java.util.Stack;

public class ValidateBinarySearchTree {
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

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

//     Solution
    static class Solution {

        public boolean isValidBST(TreeNode root) {
            return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
        }

        public boolean validate(TreeNode node, long min, long max) {

            // Empty tree is a valid BST
            if (node == null) {
                return true;
            }

            // Node must be inside the allowed range
            if (node.val <= min || node.val >= max) {
                return false;
            }

            // Validate left and right subtrees
            return validate(node.left, min, node.val) && validate(node.right, node.val, max);
//            left child must be between min and current node
//            right child must be between current node and max
        }
    }

    public static void main(String[] args) {

    /*
              5
             / \
            3   7
           / \ / \
          2  4 6  8

    This is a valid BST.
    */

        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(3);
        root.right = new TreeNode(7);

        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);

        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(8);

        Solution solution = new Solution();
        boolean result = solution.isValidBST(root);

        System.out.println("Is Valid BST: " + result);
    }

//    static class Solution {
//
//        public boolean isValidBST(TreeNode root) {
//
//            Stack<TreeNode> stack = new Stack<>();
//            TreeNode current = root;
//
//            long previous = Long.MIN_VALUE;
//
//            while (current != null || !stack.isEmpty()) {
//
//                while (current != null) {
//                    stack.push(current);
//                    current = current.left;
//                }
//
//                current = stack.pop();
//
//                if (current.val <= previous) {
//                    return false;
//                }
//
//                previous = current.val;
//
//                current = current.right;
//            }
//
//            return true;
//        }
//    }
}
