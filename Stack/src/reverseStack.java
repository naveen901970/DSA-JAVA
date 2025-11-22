import java.util.*;

public class reverseStack {
    
public static String reversestack(String str) {
    Stack<Character> s=new Stack<>();
    int indx=0;
    while (indx<str.length()) {
        s.push(str.charAt(indx));
        indx++;
        
    }

    StringBuilder result=new StringBuilder();
    while (!s.empty()) {
       Character curr= s.pop();
       result.append(curr);
    }
    return result.toString();
    
}
    public static void main(String[] args) {
        String str="NAVEENKUMAR REDDY K";
    System.out.println(reversestack(str));


    }
}
