
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class Top_view_tree {

    static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class Info {
        Node node;
        int level;

        public Info(Node node,int level) {
            this.node = node;
            this.level = level;
        }
    }

    public static void toview(Node root) {
        if (root == null) return;

        Queue<Info> q = new LinkedList<>();
        HashMap<Integer, Node> map = new HashMap<>();
        int min = 0, max = 0;

        q.add(new Info(root, 0));
     

        while (!q.isEmpty()) {
            Info curr = q.remove();
            




             /*
                 1
               /   \
             2       3
           /  \       \
          4    5       6
        */
            // First time visiting this horizontal level
            if (!map.containsKey(curr.level)) {
                map.put(curr.level, curr.node);
            }

            // Left child
            if (curr.node.left != null) {
                q.add(new Info(curr.node.left, curr.level - 1));
                min = Math.min(min, curr.level - 1);
            }

            // Right child
            if (curr.node.right != null) {
                q.add(new Info(curr.node.right, curr.level + 1));
                max = Math.max(max, curr.level + 1);
            }
        }

        // Print top view
        for (int i = min; i <= max; i++) {
            System.out.print(map.get(i).data + " ");
        }
    }

    public static void main(String[] args) {
        /*
                 1
               /   \
             2       3
           /  \       \
          4    5       6
        */

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);

        toview(root); // Expected Output: 4 2 1 3 6
    }
}
