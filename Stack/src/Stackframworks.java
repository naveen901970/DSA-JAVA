import java.util.*;


public class Stackframworks {
    Stack<Integer> s =new Stack<>();

    s.push(1);
    s.push(2);
    s.push(3);
   while(!s.isempty()){
    System.out.println(s.peek());
    s.pop();
   }

}
