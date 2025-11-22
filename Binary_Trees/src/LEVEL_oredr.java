import java.util.*;

public class LEVEL_oredr {
    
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
 
    static class BinaryTree {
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


    
}
  

public static void LEVELs_oredr_of_tree(Node root) {
    if(root==null){
        return ;
    }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while(!q.isEmpty()){
            Node currentNode=q.remove();
            if(currentNode==null){
                System.out.println("");
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
                
            }else{

                System.out.print(currentNode.data+" ");
                if(currentNode.left!=null){
                    q.add(currentNode.left);
                }
                  if(currentNode.right!=null){
                    q.add(currentNode.right);
                }
            }


        }

    
}

    public static void main(String[] args) {
        int NODE[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,9,-1,-1};
        BinaryTree tree=new BinaryTree();
        Node root=tree.buildtree(NODE);
      
        LEVELs_oredr_of_tree(root);
        

        
    }
}
