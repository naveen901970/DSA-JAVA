public class HIGHT_of_tree {
    

    static class  Node {
     int data;
     Node left;
     Node right;
         
     public Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
     }
    }
     public static int HIGHT_check(Node root) {
        if(root==null){
            return 0;
        }
        int lh=HIGHT_check(root.left);
        int rh=HIGHT_check(root.right);
        return Math.max(lh,rh)+1;
     }
/*
             1                    
           /   \
         2       3
       /  \       \
      4    5       6

   */

     public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

         int hight=HIGHT_check(root);
         System.out.println("THe hight of tree is =>"+ hight);
    }
}
