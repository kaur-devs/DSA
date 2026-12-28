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
    int idx=0;
    HashMap<Integer,Integer> map=new HashMap<>();
    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        for(int i=0;i<postorder.length;i++){
            map.put(postorder[i],i);
        }
        return makeTree(0,preorder.length-1,postorder,preorder);
    }
    public TreeNode makeTree(int start,int end,int postorder[],int preorder[]){
        if(start>end || idx==preorder.length){
            return null;
        }
        int rootVal=preorder[idx++];
        TreeNode rootNode=new TreeNode(rootVal);
        if(start==end || idx==preorder.length){
            return rootNode;
        }
        int leftRootVal=preorder[idx];
        int leftIdx=map.get(leftRootVal);
        rootNode.left=makeTree(start,leftIdx,postorder,preorder);
        rootNode.right=makeTree(leftIdx+1,end-1,postorder,preorder);
        return rootNode;
    }
}