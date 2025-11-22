public class Diameter_of_trees {
    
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
     public static int SUM(Node root) {
        if(root==null){
            return 0;
        }
        
        int lestsum=SUM(root.left);
        int rightsum=SUM(root.right);
        return lestsum+rightsum+root.data;
     }

     public static int HIGHT_check(Node root) {
        if(root==null){
            return 0;
        }
        int lh=HIGHT_check(root.left);
        int rh=HIGHT_check(root.right);
        return Math.max(lh,rh)+1;
     }

     public static int Diameter_of_tree(Node root) {
        if(root==null){
            return 0;
        }

        int leftDiameter=Diameter_of_tree(root.left);
        int lefthight=HIGHT_check(root.left);
        int RightDiameter=Diameter_of_tree(root.right);
        int righthight=HIGHT_check(root.right);

        int slefdiameter=lefthight+righthight+1;
        return Math.max(slefdiameter,Math.max(leftDiameter,RightDiameter));
        
     }


     public static void main(String[] args) {

  /*
   *         1                    
           /   \
         2       3
       /  \       \
      4    5       6

   */


        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
       
        root.right.right = new Node(6);

         int hight=SUM(root);
         System.out.println("THe sum of tree node is =>"+ hight);

         int diameter=Diameter_of_tree(root);
         System.out.println("the diameter of a tree is:="+diameter);
    }


}
