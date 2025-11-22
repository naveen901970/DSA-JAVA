import java.util.Stack;

public class reversestackusingstack {
      public static void pushatbuttom(Stack<Integer> stck ,int data) {
        if(stck.isEmpty()){
            stck.push(data);
            return;
        }
        int top=stck.pop();
        pushatbuttom(stck, data);
        stck.push(top);
        
    }
    
      public static void reversstack(Stack<Integer>s) {
    if(s.isEmpty()){
            
            return;
        }

        int top=s.pop();
        reversstack(s);
        pushatbuttom(s, top);

      }

      public static void printthestack(Stack<Integer> s) {
         while (!s.empty()) {
            int top=s.pop();
            System.out.println(top);
          
            
         }
      }

      public static void main(String[] args) {
        Stack<Integer>s=new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
       //==3==2==1
         reversstack(s);
         printthestack(s);
         //==1==2==3
 
 


      }




}
