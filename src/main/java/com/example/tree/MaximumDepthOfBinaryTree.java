package com.example.tree;

import java.util.LinkedList;
import java.util.Queue;

public class MaximumDepthOfBinaryTree {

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

        static class Solution {

            public int maxDepth(TreeNode root) {

                if (root == null) {
                    return 0;
                }

                int leftDepth = maxDepth(root.left);
                int rightDepth = maxDepth(root.right);

                return 1 + Math.max(leftDepth, rightDepth);
            }
        }

        public static void main(String[] args) {

        /*
                 3
                / \
               9   20
                  /  \
                 15   7
        */

            // Create binary tree
            TreeNode root = new TreeNode(3);
            root.left = new TreeNode(9);
            root.right = new TreeNode(20);
            root.right.left = new TreeNode(15);
            root.right.right = new TreeNode(7);

            Solution solution = new Solution();
            int result = solution.maxDepth(root);

            System.out.println("Maximum Depth: " + result);
        }

//    static class Solution {
//
//        public int maxDepth(TreeNode root) {
//
//            if (root == null) {
//                return 0;
//            }
//
//            Queue<TreeNode> queue = new LinkedList<>();
//            queue.offer(root);
//
//            int depth = 0;
//
//            while (!queue.isEmpty()) {
//
//                int size = queue.size();
//                depth++;
//
//                for (int i = 0; i < size; i++) {
//
//                    TreeNode node = queue.poll();
//
//                    if (node.left != null) {
//                        queue.offer(node.left);
//                    }
//
//                    if (node.right != null) {
//                        queue.offer(node.right);
//                    }
//                }
//            }
//
//            return depth;
//        }
//    }
}
