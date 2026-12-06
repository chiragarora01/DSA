// Last updated: 6/12/2026, 2:26:47 pm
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

        return buildNode(nums,0, nums.length-1);
    }

    private TreeNode buildNode(int[] nums, int left,int right){
        if(left>right) return null;
        int mid = left + (right - left)/2;

        TreeNode head = new TreeNode(nums[mid]);

        head.left = buildNode(nums,left,mid-1);
        head.right = buildNode(nums,mid+1,right);
        return head;
    }
}