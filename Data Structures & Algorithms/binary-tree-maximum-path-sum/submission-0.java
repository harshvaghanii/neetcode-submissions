class Solution {
    public int maxPathSum(TreeNode root) {
        if (root == null)
            return 0;
        Info info = util(new Info(root));
        return info.maxSum;
    }

    public Info util(Info info) {
        if (info.node == null) {
            return info;
        }
        Info left = util(new Info(info.node.left));
        Info right = util(new Info(info.node.right));

        int maxCurrentSum = Math.max(left.currSum, right.currSum);
        info.currSum = Math.max(info.node.val, info.node.val + maxCurrentSum);
        int maxSumForNode = Math.max(info.currSum, info.node.val + left.currSum + right.currSum);
        info.maxSum = Math.max(maxSumForNode, Math.max(left.maxSum, right.maxSum));

        return info;

    }

}

class Info {
    TreeNode node;
    int currSum;
    int maxSum;

    public Info(TreeNode node) {
        this.node = node;
        this.maxSum = Integer.MIN_VALUE;
    }

}
