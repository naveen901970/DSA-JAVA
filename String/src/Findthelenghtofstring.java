public class Findthelenghtofstring {
    public static void nav(String[] args) {
        String str = "abcd";
        int count = 0;

        for (char ch : str.toCharArray()) {
            count++;
        }

        System.out.println("Length of the string is: " + count);
    }
public static void main(String[] args) {
        String str = "abcd";
        int count = 0;

        try {
            while (true) {
                System.out.println(str.charAt(count));
                count++;
            }
        } catch (Exception e) {
            // Reached end of string
        }

        System.out.println("Length of the string is: " + count);
    }
}

    

