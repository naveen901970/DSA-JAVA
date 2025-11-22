public class DIameter_in_Optisimed {
    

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
     
     

    static class Info{
        int dia;
        int hig;

        public Info(int dia,int hig){
            this.dia=dia;
            this.hig=hig;
        }
    }

 /*
   *         1                    
           /   \
         2       3
       /  \       \
      4    5       6

   */

    public static Info Diameter(Node root) {
        if(root==null){
            return new Info(0,0);
        }
        Info leftinfo=Diameter(root.left);
        Info rigInfo=Diameter(root.right);

        int hig=Math.max(leftinfo.hig,rigInfo.hig)+1;
        int dia=Math.max(Math.max(leftinfo.dia, rigInfo.dia), leftinfo.hig+rigInfo.hig+1);
        return new Info(dia, hig);
        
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

      
     

         System.out.println("the diameter of a tree is := " + Diameter(root).dia);

         System.out.println("the diameter of a tree is:="+Diameter(root).hig);
    }


}
