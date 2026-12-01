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
    List<List<Integer>> list = new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<Integer> sublist = new ArrayList<>();
        if(root == null){
            return list;
        }
        findPaths(root,targetSum,sublist);
        return list;
    }
    public void findPaths(TreeNode root,int targetSum,List<Integer> sublist){
        if(root == null){
            return;
        }
        sublist.add(root.val);
        if(targetSum == root.val && root.left == null && root.right == null){
            list.add(new ArrayList<>(sublist));
        }
        else{
            findPaths(root.left,targetSum-root.val,sublist);
            findPaths(root.right,targetSum-root.val,sublist);
        }
        sublist.remove(sublist.size()-1);
    }
}