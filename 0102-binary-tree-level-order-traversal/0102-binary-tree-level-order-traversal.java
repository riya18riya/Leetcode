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

    // Level Order Traversal
    public List<List<Integer>> levelOrder(TreeNode root) {

        List<List<Integer>> result = new ArrayList<>();  // [                ]

        if (root == null){
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();

        queue.add(root);  //put root in queue

        while(!queue.isEmpty()) {

            int size = queue.size();  //no. of nodes in current node

            List<Integer> level = new ArrayList<>(); //  [ , ] , [ , ] , [ , ]

            for(int i = 0; i < size; i++) {   //process current level

                TreeNode current = queue.poll();

                level.add(current.val);    //current node value 

                if(current.left != null){  // add left child
                    queue.add(current.left);
                }

                if(current.right != null){  // add right child
                    queue.add(current.right);
                }

            }
            result.add(level);     //add current level to result
        }
        return result;
    }
}