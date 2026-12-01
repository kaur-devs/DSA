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
        if(root==null){
            return list;
        }
        findPath(root,targetSum,sublist);
        return list;
    }
    public void findPath(TreeNode root,int targetSum,
    List<Integer> sublist){
        if(root==null){
            return;
        }
        sublist.add(root.val);
        int k=targetSum-root.val;
        if(root.left==null && root.right==null && k==0){
            list.add(new ArrayList<>(sublist));
        }
        else {
            findPath(root.left,k,sublist);
            findPath(root.right,k,sublist);
        }
        sublist.remove(sublist.size()-1);
    }
}