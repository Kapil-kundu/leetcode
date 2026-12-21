

/**
 *
 *     we traverse this tree using bfs approach(level by level)
 *     and according to the level we check our value meet
 *      the given conditions or not 
 *     IF not then we return false else true if the complete
 *      tree is visited
 **/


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
    public boolean isEvenOddTree(TreeNode root) {
        
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        int level = 0;

        while(!q.isEmpty()) {

            int size = q.size();

            int prev;
            if(level % 2 == 0) { // even level   -> increasing 
                prev = Integer.MIN_VALUE;
            } else {
                prev = Integer.MAX_VALUE;
            }

            for(int i = 0; i < size; i++) {
                TreeNode curr = q.poll();

                if(level % 2 == 0) {
                    // at even level we need all odd values and they must be in strictly incresing order
                    if(curr.val % 2 == 0 || curr.val <= prev) {
                        return false;
                    }
                } else {
                    if(curr.val % 2 != 0 || curr.val >= prev) {
                        return false;
                    }
                }

                prev = curr.val;

                if(curr.left != null)  {
                    q.add(curr.left);

                }

                if(curr.right != null) {
                    q.add(curr.right);
                }
            }

            level++;
        }

        return true;
    }
}