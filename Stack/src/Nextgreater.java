import java.util.*;

public class Nextgreater {

    public static void theNextGreaterElement(int arr[]) {
        Stack<Integer> S = new Stack<>();
        int n = arr.length;
        int[] nextgreater = new int[n];

        for (int i = n-1; i>=0; i--) {
            while (!S.isEmpty() && arr[S.peek()] <= arr[i]) {
                S.pop();
            }

            if (S.isEmpty()) {
                nextgreater[i] = -1;
            } else {
                nextgreater[i] = arr[S.peek()];
            }

            S.push(i);
        }

        // Output the result
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i] + " --> " + nextgreater[i]);
        }
    }

    public static void main(String[] args) {
        int arr[] = {6, 8, 0, 1, 3};
        theNextGreaterElement(arr);
    }
}
