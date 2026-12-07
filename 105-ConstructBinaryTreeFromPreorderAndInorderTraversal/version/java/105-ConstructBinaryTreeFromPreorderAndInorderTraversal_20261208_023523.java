// Last updated: 8/12/2026, 2:35:23 am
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
    int preInx=0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {

        Map<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }

        return solve(0,inorder.length-1,preorder,map);
        
    }

    private TreeNode solve(int current,int last,int[] preorder,Map<Integer,Integer> map){
        if(last<current) return null;
        int val = preorder[preInx++];
        TreeNode head = new TreeNode(val);
        int mid = map.get(val);
        head.left = solve(current,mid-1,preorder,map);
        head.right = solve(mid+1,last,preorder,map);
        return head;
    }
}


