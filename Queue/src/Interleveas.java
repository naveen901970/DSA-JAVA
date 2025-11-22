import java.util.*;

public class Interleveas {
    
   public static void Up_and_down (Queue<Integer> queue1) {
        Queue<Integer> queue2 = new LinkedList<>();
        int size = queue1.size();
        for(int i=0;i<size/2;i++){
            queue2.add(queue1.remove());


        }

      while(!queue2.isEmpty()){
        queue1.add(queue2.remove());
        queue1.add(queue1.remove());

      }
   }

    public static void main(String[] args) {
        Queue<Integer> queue1 = new LinkedList<>();
        queue1.add(1);
        queue1.add(2);
        queue1.add(3);
        queue1.add(4);
        queue1.add(5);
        queue1.add(6);
        queue1.add(7);
        queue1.add(8);
        queue1.add(9);
        queue1.add(10);

        Up_and_down(queue1);
   while (!queue1.isEmpty()) {
    System.err.print(queue1.remove()+" ");
    
   }

    }
}
