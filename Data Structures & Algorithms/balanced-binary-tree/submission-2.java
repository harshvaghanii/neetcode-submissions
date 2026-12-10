/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public boolean isBalanced(TreeNode root) {
        Info rootInfo = height(new Info(root));
        return util(rootInfo);
    }

    private boolean util(Info info) {
        if (info.node == null) {
            return true;
        }
        if (Math.abs(info.left.height - info.right.height) > 1) {
            return false;
        }
        return util(info.left) && util(info.right);
    }

    private Info height(Info info) {
        TreeNode node = info.node;
        if (node == null) {
            return info;
        }
        Info left = height(new Info(node.left));
        Info right = height(new Info(node.right));
        info.height = 1 + Math.max(left.height, right.height);
        info.left = left;
        info.right = right;
        return info;
    }
}

class Info {
    TreeNode node;
    int height;
    Info left;
    Info right;

    public Info(TreeNode node) {
        this.node = node;
    }
}
