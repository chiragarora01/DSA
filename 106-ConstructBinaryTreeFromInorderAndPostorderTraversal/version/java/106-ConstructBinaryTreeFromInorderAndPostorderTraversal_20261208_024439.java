// Last updated: 8/12/2026, 2:44:39 am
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
    int preIdx;
    Map<Integer,Integer> map;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        preIdx = postorder.length-1;
        map = new HashMap<>();

        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }

        return solve(0,inorder.length-1,postorder);
    }

    private TreeNode solve(int left,int right, int[] postorder){
        if(right<left) return null;

        int val = postorder[preIdx--];

        TreeNode head = new TreeNode(val);

        int mid = map.get(val);

        head.right = solve(mid+1,right,postorder);

        head.left = solve(left,mid-1,postorder);

        return head;
    }
}