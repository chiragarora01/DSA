// Last updated: 8/12/2026, 12:56:04 pm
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
    public TreeNode bstFromPreorder(int[] preorder) {

        return solve(preorder,Integer.MIN_VALUE,Integer.MAX_VALUE);
        
    }

    public TreeNode solve(int[] preorder,int min,int max){
        if(idx>=preorder.length) return null;

        int val = preorder[idx];

        if(val<=min || val>= max) return null;

        idx++;

        TreeNode root =new TreeNode(val);

        root.left = solve(preorder,min, val);
        root.right = solve(preorder,val,max);
        return root;
    }
}