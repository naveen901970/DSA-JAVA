public class App {

    public static class Queue {
        int arr[];
        int size;
        int rear;

        Queue(int n){
            arr = new int[n];
            size = n;
            rear = -1;
        }

        public boolean isEmpty() {
            return rear == -1;
        }
        
        public void display() {
    if (isEmpty()) {
        System.out.println("Queue is empty");
        return;
    }
    System.out.print("Queue: ");
    for (int i = 0; i <= rear; i++) {
        System.out.print(arr[i] + " ");
    }
    System.out.println();
}

        public void add(int data) {
            if (rear == size - 1) {
                System.out.println("The queue is full");
                return;
            }
            rear++;
            arr[rear] = data;
        }

        public int remove() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            int front = arr[0];
            for (int i = 0; i < rear; i++) {
                arr[i] = arr[i + 1];
            }
            rear--;
            return front;
        }

        public int peek() {
            return arr[0];
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue(5);  // ✅ Directly create object since Queue is static
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
q.display();  // ✅ Show queue before removal

    while(!q.isEmpty()) {
        System.out.println("Peek: " + q.peek());
        q.remove();
    }

    q.display();  // ✅ Show queue after removal

    }
}
