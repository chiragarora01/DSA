// Last updated: 6/12/2026, 11:52:18 pm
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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        if(root==null) return ans;

        Deque<TreeNode> dq = new ArrayDeque<>();

        TreeNode curr = root;

        while(curr!=null || !dq.isEmpty()){

            while(curr!=null){
                dq.push(curr);
                curr = curr.left;
            }
            curr = dq.pop();
            ans.add(curr.val);
            curr = curr.right;
        }

        

        // inOrder(root,ans);
        return ans;
    }

    private void inOrder(TreeNode root, List<Integer> ans){
        if(root==null) return;

        inOrder(root.left,ans);
        ans.add(root.val);
        inOrder(root.right,ans);

    }
}