import java.util.*;

public class PARENTHESIS {

    public static boolean isvalid(String par) {
        Stack<Character> s = new Stack<>();

        for (int i = 0; i < par.length(); i++) {
            char ch = par.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                s.push(ch);
            } else {
                if (s.empty()) return false;

                char top = s.peek();
                if ((top == '(' && ch == ')') ||
                    (top == '{' && ch == '}') ||
                    (top == '[' && ch == ']')) {
                    s.pop();
                } else {
                    return false;
                }
            }
        }

        return s.isEmpty(); // Return true if all brackets matched
    }

    public static void main(String[] args) {
        String par = "[[(({{(({})[(){}{[]}])}}))]]";
        if (isvalid(par)) {
            System.out.println("The given string has correctly ordered parentheses.");
        } else {
            System.out.println("The string is not valid.");
        }
    }
}
