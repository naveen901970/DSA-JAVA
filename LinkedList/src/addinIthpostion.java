import java.util.LinkedList;

public class addinIthpostion {

       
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

    public static void addLas(int data) {
        Node newnode=new Node(data);
        size++;
        if(head==null){
            head=tail=newnode;
            return;
        }
        tail.next=newnode;
        tail=newnode;

    }
  public void addithpotion(int index ,int data){

    Node teap=head;
    int i=0;
    while (i<index-1) {
        teap=teap.next
        i++;
    }
    teap.next=
  }

    public static void main(String[] args) {
        LinkedList<Integer> ll=new LinkedList<>();
        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);
        System.out.println(ll);
        

        

    }
}
