class Solution {
    public int maxDepth(TreeNode root){
        if(root == null)
         return 0;

         int leftDepth = maxDepth(root.left);
         int rightDepth = maxDepth(root.right);
         int depth = Math.max(leftDepth,rightDepth)+1;

         return depth;
    }
    public boolean isBalanced(TreeNode root) {
        if(root == null || (root.left == null && root.right == null)){
            return true;
        }
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);

        int heightBalance = leftDepth-rightDepth;
        int heightBalancee = rightDepth-leftDepth;

        if(heightBalance > 1 || heightBalancee > 1){
            return false;
        }
        return isBalanced(root.left) && isBalanced(root.right);
     }
}
