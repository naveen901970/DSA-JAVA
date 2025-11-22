
import java.util.*;

public class FrisNonRepeatingCharacters {



    public static char  printFirstNonRepeating(String str)
 {
        int ferq[]=new int[26];
        Queue<Character> queue = new LinkedList<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            ferq[ch - 'a']++;
            queue.add(ch);

            while (!queue.isEmpty() && ferq[queue.peek() - 'a'] > 1) {
                queue.remove();
            }

            if (queue.isEmpty()) {
                System.out.print("-1 ");
            } else {
                System.out.print(queue.peek() + " ");
            }
        }

        return queue.peek();

    
        
       
        
    }


    public static void main(String[] args) {
        
        String str = "aabccxb";
        System.out.println("");
        System.out.println("\nthe first non-repeating character in the string is: "+printFirstNonRepeating(str));
    }


   

	
}
