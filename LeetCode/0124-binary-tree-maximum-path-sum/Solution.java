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
    private int max=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        giveAnswer(root);
        return max;
    }
    public int giveAnswer(TreeNode root){
        if(root==null){
            return 0;
        }
        int leftSubtreeSum=Math.max(giveAnswer(root.left),0);
        int rightSubtreeSum=Math.max(giveAnswer(root.right),0);
        int currAns=root.val+leftSubtreeSum+rightSubtreeSum;
        max=Math.max(max,currAns);
        return root.val+Math.max(leftSubtreeSum,rightSubtreeSum);
    }
}