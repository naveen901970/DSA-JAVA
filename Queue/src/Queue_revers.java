import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Queue_revers {
    


    public static void queuereverse(Queue<Integer> qu1) {
        Stack<Integer> s=new Stack<>();

        while (!qu1.isEmpty()) {
            s.add(qu1.remove());
            
        }
        while (!s.isEmpty()) {
            qu1.add(s.pop());
            
        }
    }


    public static void main(String[] args) {
        
        Queue<Integer> qu1=new LinkedList<>();
        qu1.add(1);
        qu1.add(2);
        qu1.add(3);
        qu1.add(4);
        qu1.add(5);
       
        System.out.println("Original Queue:");
        for (int item : qu1) {
            System.out.print(item + " ");
        }
        System.out.println();

        queuereverse(qu1);

        System.out.println("Reversed Queue:");
        while (!qu1.isEmpty()) {
            System.out.print(qu1.remove() + " ");
        }
}
}
