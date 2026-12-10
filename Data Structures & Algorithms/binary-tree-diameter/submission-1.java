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
    public int diameterOfBinaryTree(TreeNode root) {
        Info info = new Info(root);
        return util(info).diameter;
    }

    public Info util(Info info) {
        TreeNode node = info.node;
        if (node == null) {
            info.height = 0;
            info.diameter = 0;
            return info;
        }

        Info leftInfo = util(new Info(node.left));
        Info rightInfo = util(new Info(node.right));

        info.height = 1 + Math.max(leftInfo.height, rightInfo.height);
        int currDiam = leftInfo.height + rightInfo.height;
        info.diameter = Math.max(currDiam, Math.max(leftInfo.diameter, rightInfo.diameter));

        return info;
    }
}

class Info {
    TreeNode node;
    int height;
    int diameter;

    public Info(TreeNode node) {
        this(node, 0, 0);
    }

    public Info(TreeNode node, int height, int diameter) {
        this.node = node;
        this.height = height;
        this.diameter = diameter;
    }
}