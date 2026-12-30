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
    private int count = 0;

    public void dfs(TreeNode currentNode, int parentVal) {
        if (currentNode == null) return;

        if (currentNode.val >= parentVal) {
            this.count += 1;
        }

        dfs(currentNode.left, Math.max(currentNode.val, parentVal));
        dfs(currentNode.right, Math.max(currentNode.val, parentVal));
    }

    public int goodNodes(TreeNode root) {
        if (root == null) {
            return this.count;
        }

        dfs(root, -101);
        return this.count;       
    }
}








