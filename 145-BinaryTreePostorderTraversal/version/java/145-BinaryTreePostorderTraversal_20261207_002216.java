// Last updated: 7/12/2026, 12:22:16 am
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
    public List<Integer> postorderTraversal(TreeNode root) {

    List<Integer> ans = new ArrayList<>();

    if (root == null) return ans;

    Deque<TreeNode> stack = new ArrayDeque<>();

    stack.push(root);

    while (!stack.isEmpty()) {

        TreeNode curr = stack.pop();

        ans.add(curr.val);

        // Push LEFT first
        if (curr.left != null) {

            stack.push(curr.left);
        }

        // Push RIGHT second
        if (curr.right != null) {

            stack.push(curr.right);
        }
    }

    // Reverse Root-Right-Left
    Collections.reverse(ans);

    return ans;
}

    private void postOrder(TreeNode root, List<Integer>  ans){
        if(root==null) return;
        
        postOrder(root.left,ans);
        postOrder(root.right,ans);
        ans.add(root.val);
    }
}