// Last updated: 8/12/2026, 2:20:22 am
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
    public TreeNode sortedArrayToBST(int[] nums) {

        return solve(0,nums.length-1,nums);
        
    }

    public TreeNode solve(int low,int high,int[] nums){
        if(high<low) return null;

        int mid = low + (high-low)/2;

        TreeNode head = new TreeNode(nums[mid]);

        head.left = solve(low,mid-1,nums);
        head.right = solve(mid+1,high,nums);

        return head;
    }
}