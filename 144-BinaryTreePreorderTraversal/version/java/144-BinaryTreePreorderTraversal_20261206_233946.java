// Last updated: 6/12/2026, 11:39:46 pm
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
    public List<Integer> preorderTraversal(TreeNode root) {

        List<Integer> ans = new ArrayList<>();
        Deque<TreeNode> dq = new ArrayDeque<>();
        if (root == null) return ans;

        dq.push(root);

        while(!dq.isEmpty()){
            TreeNode curr = dq.pop();
            ans.add(curr.val);
            if(curr.right!=null){
                dq.push(curr.right);
            }
            if(curr.left!=null){
                dq.push(curr.left);
            }
        }

    //  preOrder(root,ans);
     return ans;
    }

    private void preOrder(TreeNode root, List<Integer> ans){
        if(root==null) return ;
        ans.add(root.val);
        preOrder(root.left,ans);
        preOrder(root.right,ans);
    }

}