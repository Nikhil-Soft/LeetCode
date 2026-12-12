package com.example.tree;

public class LowestCommonAncestor {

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

        public TreeNode lowestCommonAncestor(
                TreeNode root,
                TreeNode p,
                TreeNode q) {

            // If root is null, or root is p or q
            if (root == null || root == p || root == q) {
                return root;
            }

            // Search in left subtree
            TreeNode left = lowestCommonAncestor(
                    root.left,
                    p,
                    q
            );

            // Search in right subtree
            TreeNode right = lowestCommonAncestor(
                    root.right,
                    p,
                    q
            );

            // p and q are found in different subtrees
            if (left != null && right != null) {
                return root;
            }

            // Return whichever side found p or q
            return left != null ? left : right;
        }
    }

    public static void main(String[] args) {

    /*
                3
               / \
              5   1
             / \ / \
            6  2 0  8
              / \
             7   4

        p = 5
        q = 1

        Lowest Common Ancestor = 3
    */

        // Create root
        TreeNode root = new TreeNode(3);

        // Level 1
        root.left = new TreeNode(5);
        root.right = new TreeNode(1);

        // Level 2
        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);

        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);

        // Level 3
        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);

        // IMPORTANT:
        // Keep references to the actual nodes
        TreeNode p = root.left;        // Node 5
        TreeNode q = root.right;       // Node 1

        Solution solution = new Solution();
        TreeNode result = solution.lowestCommonAncestor(
                root,
                p,
                q
        );

        System.out.println("Node p: " + p.val);
        System.out.println("Node q: " + q.val);
        System.out.println("Lowest Common Ancestor: " + result.val);
    }
}
