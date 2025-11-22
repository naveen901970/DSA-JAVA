public class Build_tree_in_preoreder {

    static class Node {
        int data;
        Node right;
        Node left;
          
        public Node(int data){
          this.data=data;
          this.right=null;
          this.left=null;

        }
    
        
    }

    static  class BinaryTree{

        static int indx=-1;
        public static Node buildtree(int NODE[]) {
            indx++;
            if(NODE[indx]==-1){
                return null;

            }

            Node newnode=new Node(NODE[indx]);
            newnode.left=buildtree(NODE);
            newnode.right=buildtree(NODE);

            return newnode;

          

            
        }

          public static void PreOredr(Node root){
                if(root==null){
                    System.out.print(-1+"->");
                    return ;
                }
                System.out.print(root.data+"->");
                PreOredr(root.left);
                PreOredr(root.right);
            }

              public static void inoredr(Node root){
                if(root==null){
                    System.out.print(-1+"->");
                    return ;
                }

                inoredr(root.left);
                System.out.print(root.data+"->");
                
                inoredr(root.right);
            }
    }
    //
    //     1
    //    / \
    //   2   3
    //  / \    \
    // 4   5    6
    //            \
    //             9

    //
    public static void main(String[] args) throws Exception {
        int NODE[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,9,-1,-1};
        BinaryTree tree=new BinaryTree();
        Node root=tree.buildtree(NODE);
        System.out.println("The root data is->"+root.data);

      tree.PreOredr(root);
      System.out.println();
      tree.inoredr(root);

    }
}
