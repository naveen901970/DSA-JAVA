public class practice {
    public static String removeDuplicates(String name, int index, StringBuilder newStr, boolean[] map) {
        if (index == name.length()) {
            return newStr.toString(); // ✅ base case return
        }

        char ch = name.charAt(index);
        if (map[ch - 'a']) {
            return removeDuplicates(name, index + 1, newStr, map); // ✅ return the recursive call
        } else {
            map[ch - 'a'] = true;
            return removeDuplicates(name, index + 1, newStr.append(ch), map); // ✅ return with append
        }
    }

    public static void main(String[] args) {
        String name = "aapnnaccll";
        System.out.println(removeDuplicates(name, 0, new StringBuilder(), new boolean[26]));
    }
}
