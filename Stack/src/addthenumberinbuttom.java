import java.util.*;


public class addthenumberinbuttom {
    public static void pushatbuttom(Stack<Integer> stck ,int data) {
        if(stck.isEmpty()){
            stck.push(data);
            return;
        }
        int top=stck.pop();
        pushatbuttom(stck, data);
        stck.push(top);
        
    }
    public static void main(String[] args) {
        Stack<Integer> stck=new Stack<>();
        stck.push(1);
        stck.push(2);
        stck.push(3);

          pushatbuttom(stck,4);
          while(!stck.isEmpty()){
             System.out.println(stck.pop());
          }
    }
}
