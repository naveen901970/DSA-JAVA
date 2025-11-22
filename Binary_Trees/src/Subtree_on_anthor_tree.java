import javax.swing.tree.TreeNode;
public class Subtree_on_anthor_tree {

    static class TreeNode {
        int val; 
        TreeNode left; 
        TreeNode right; 

        TreeNode() {} 
        TreeNode(int val) { this.val = val; } 
        TreeNode(int val, TreeNode left, TreeNode right) { 
            this.val = val; 
            this.left = left; 
            this.right = right; 
        } 
    }

    static class Solution {
        public boolean Isidentical(TreeNode node, TreeNode subRoot) {
            if (node == null && subRoot == null) {
                return true;
            }
            if (node == null || subRoot == null || node.val != subRoot.val) {


                return false;
            }
            if(!Isidentical(node.left, subRoot.left)){
                return false;
            }
            if(!Isidentical(node.right, subRoot.right)){
                return false;
            }
            return  true;
        }

        public boolean isSubtree(TreeNode root, TreeNode subRoot) {
            if (root == null) {
                return false;
            }
            if(root.val==subRoot.val){
                if (Isidentical(root, subRoot)) {
                return true;
            }
            }
            return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
        }
    }
    //          1                    
    //        /   \
    //      2       3
    //    /  \       \
    //   4    5       6

     //          1                    
    //        /   \
    //      2       3
    //    /  \       \
    //   4    5       6
   //          \
   //           8

   ///     |


    //         2      
    // //    /  \       \
    // //   4    5 

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(4);
        root.right = new TreeNode(5);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(2);

        TreeNode subRoot = new TreeNode(4);
        subRoot.left = new TreeNode(1);
        subRoot.right = new TreeNode(2);

        Solution sol = new Solution();
        boolean ans = sol.isSubtree(root, subRoot);
        System.out.println(ans); // Expected: true
    }
}
