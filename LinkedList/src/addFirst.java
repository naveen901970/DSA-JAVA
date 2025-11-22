import java.util.LinkedList;




public class addFirst {


    public  static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;
        }


    }

    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int data) {
        Node newnode=new Node(data);
        if(head==null){
            head=tail=newnode;
            return;
        }
        newnode.next=head;
        head=newnode;

    }
    public static void main(String[] args)  {
    LinkedList<Integer> LL=new LinkedList<>();
       
         LL.addFirst(6);
         LL.addFirst(5);
         LL.addFirst(4);
         LL.addFirst(3);
         LL.addFirst(2);
         LL.addFirst(1);
        System.out.println(LL);


 

    }
}
