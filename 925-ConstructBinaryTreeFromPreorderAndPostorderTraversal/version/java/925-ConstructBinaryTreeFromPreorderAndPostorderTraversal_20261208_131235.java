// Last updated: 8/12/2026, 1:12:35 pm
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
    Map<Integer,Integer> map ;
    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {

            map = new HashMap<>();

            for(int i=0;i<postorder.length;i++){
                map.put(postorder[i],i);
            }

            return solve(preorder,0,postorder.length-1);
        
    }

    private TreeNode solve(int[] preorder, int left, int right){
        if(left>right) return null;

        int val =  preorder[idx++];

        TreeNode head = new TreeNode(val);
        if(left==right) return head;

        int mid = map.get(preorder[idx]);

        head.left = solve(preorder, left, mid);
        head.right = solve(preorder, mid+1, right-1);

        return head;

    }
}