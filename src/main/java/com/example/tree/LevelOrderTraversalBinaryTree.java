package com.example.tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class LevelOrderTraversalBinaryTree {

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

    static class Solution {
        public List<List<Integer>> levelOrder(TreeNode root) {

            List<List<Integer>> result = new ArrayList<>();

            if (root == null) {
                return result;
            }

            Queue<TreeNode> queue = new LinkedList<>();
            queue.offer(root);

            while(!queue.isEmpty()){

                int levelSize = queue.size();

                List<Integer> currentLevel = new ArrayList<>();

                for (int i = 0; i < levelSize; i++){

                    TreeNode node = queue.poll();
                    currentLevel.add(node.val);

                    if (node.left != null) {
                        queue.offer(node.left);
                    }

                    if (node.right != null) {
                        queue.offer(node.right);
                    }

                }
                result.add(currentLevel);
            }
            return result;

        }

    }


        public static void main(String[] args) {

        /*
                    3
                   / \
                  9   20
                     /  \
                    15   7

            Level 0: [3]
            Level 1: [9, 20]
            Level 2: [15, 7]
        */

            // Create binary tree
            TreeNode root = new TreeNode(3);

            root.left = new TreeNode(9);
            root.right = new TreeNode(20);

            root.right.left = new TreeNode(15);
            root.right.right = new TreeNode(7);

            // Create Solution object
            Solution solution = new Solution();

            // Call levelOrder()
            List<List<Integer>> result = solution.levelOrder(root);

            // Print result
            System.out.println("Level Order Traversal:");

            System.out.println(result);
        }

}
