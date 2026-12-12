package com.example.tree;

import java.util.LinkedList;
import java.util.Queue;

public class InvertBinaryTree {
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

//    static class Solution {
//
//        public TreeNode invertTree(TreeNode root) {
//
//            if (root == null) {
//                return null;
//            }
//
//            // Swap left and right
//            TreeNode temp = root.left;
//            root.left = root.right;
//            root.right = temp;
//
//            // Invert left subtree
//            invertTree(root.left);
//
//            // Invert right subtree
//            invertTree(root.right);
//
//            return root;
//        }
//    }

    static class Solution{
        public TreeNode invertTree(TreeNode root) {
            if (root == null) {
                return null;
            }

            TreeNode temp = root.left;
            root.left = root.right;
            root.right = temp;

            invertTree(root.left);
            invertTree(root.right);

            return root;
        }
    }

    // Print tree using Preorder Traversal
    public static void printTree(TreeNode root) {

        if (root == null) {
            return;
        }

        System.out.print(root.val + " ");

        printTree(root.left);
        printTree(root.right);
    }

    public static void main(String[] args) {

    /*
             Original Tree

                4
               / \
              2   7
             / \ / \
            1  3 6  9
    */

        // Create tree
        TreeNode root = new TreeNode(4);

        root.left = new TreeNode(2);
        root.right = new TreeNode(7);

        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);

        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(9);

        Solution solution = new Solution();
        System.out.println("Original Tree (Preorder):");
        printTree(root);

        System.out.println();

        TreeNode result = solution.invertTree(root);
        System.out.println("Inverted Tree (Preorder):");
        printTree(result);

        System.out.println();
    }

//    static class Solution {
//
//        public TreeNode invertTree(TreeNode root) {
//
//            if (root == null) {
//                return null;
//            }
//
//            Queue<TreeNode> queue = new LinkedList<>();
//            queue.offer(root);
//
//            while (!queue.isEmpty()) {
//
//                TreeNode node = queue.poll();
//
//                TreeNode temp = node.left;
//                node.left = node.right;
//                node.right = temp;
//
//                if (node.left != null) {
//                    queue.offer(node.left);
//                }
//
//                if (node.right != null) {
//                    queue.offer(node.right);
//                }
//            }
//
//            return root;
//        }
//    }
}
