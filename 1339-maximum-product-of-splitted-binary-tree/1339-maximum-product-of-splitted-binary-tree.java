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
    private long totalSum = 0;
    private long maxProduct = 0;

    public int maxProduct(TreeNode root) {
        totalSum = getSum(root);
        findMaxProduct(root);
        return (int) (maxProduct % 1_000_000_007L);
    }

    private long getSum(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return node.val + getSum(node.left) + getSum(node.right);
    }

    private long findMaxProduct(TreeNode node) {
        if (node == null) {
            return 0;
        }

        long subSum = node.val + findMaxProduct(node.left) + findMaxProduct(node.right);
        long product = subSum * (totalSum - subSum);
        if (product > maxProduct) {
            maxProduct = product;
        }

        return subSum;
    }
}