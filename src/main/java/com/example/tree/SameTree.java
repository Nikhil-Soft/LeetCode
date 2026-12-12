package com.example.tree;

public class SameTree {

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

        public boolean isSameTree(TreeNode p, TreeNode q) {

            // Both are empty
            if (p == null && q == null) {
                return true;
            }

            // One is empty, the other is not
            if (p == null || q == null) {
                return false;
            }

            // Values are different
            if (p.val != q.val) {
                return false;
            }

            // Check left and right subtrees
            return isSameTree(p.left, q.left)
                    && isSameTree(p.right, q.right);
        }
    }

    public static void main(String[] args) {

    /*
          Tree 1              Tree 2

             1                   1
            / \                 / \
           2   3               2   3
    */

        // Create Tree 1
        TreeNode p = new TreeNode(1);

        p.left = new TreeNode(2);
        p.right = new TreeNode(3);

        // Create Tree 2
        TreeNode q = new TreeNode(1);

        q.left = new TreeNode(2);
        q.right = new TreeNode(3);

        Solution solution = new Solution();
        boolean result = solution.isSameTree(p, q);
        System.out.println("Are the trees same? " + result);
    }
}
