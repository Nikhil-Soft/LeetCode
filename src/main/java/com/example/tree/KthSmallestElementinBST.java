package com.example.tree;
import java.util.*;

public class KthSmallestElementinBST {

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
        int ans = -1;
        int cnt = 0;

        public int kthSmallest(TreeNode root, int k) {
            inorder(root, k);
            return ans;
        }

        private void inorder(TreeNode root, int k) {
            if (root == null || ans != -1) {
                return;
            }

            inorder(root.left, k);

            cnt++;

            if (cnt == k) {
                ans = root.val;
                return;
            }

            inorder(root.right, k);
        }
    }


    public static void main(String[] args) {

    /*
              5
             / \
            3   6
           / \
          2   4
         /
        1

    In-order traversal:
    1, 2, 3, 4, 5, 6

    k = 3
    Answer = 3
    */

        // Create BST
        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(3);
        root.right = new TreeNode(6);

        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);

        root.left.left.left = new TreeNode(1);

        int k = 3;

        Solution solution = new Solution();

        // Call kthSmallest()
        int result = solution.kthSmallest(root, k);
        System.out.println("K = " + k);
        System.out.println("Kth Smallest Element = " + result);
    }

//    static class Solution {
//
//        public int kthSmallest(TreeNode root, int k) {
//
//            Stack<TreeNode> stack = new Stack<>();
//            TreeNode current = root;
//
//            while (current != null || !stack.isEmpty()) {
//
//                // Go as far left as possible
//                while (current != null) {
//                    stack.push(current);
//                    current = current.left;
//                }
//
//                // Process the smallest available node
//                current = stack.pop();
//
//                k--;
//
//                // kth smallest found
//                if (k == 0) {
//                    return current.val;
//                }
//
//                // Move to right subtree
//                current = current.right;
//            }
//
//            return -1;
//        }
//    }

}
