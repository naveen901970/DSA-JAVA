public class Cricularqueue {



    public static class Queue {
        int arr[];
        int size;
        int rear;
        int front;

        Queue(int n){
            arr = new int[n];
            size = n;
            rear = -1;
            front=-1;
        }

        public boolean isEmpty() {
            return rear==-1 && front==-1;
        }

        public boolean  isfull(){
            return (rear+1)%size==front;
        }
        
        public void display() {
    if (isEmpty()) {
        System.out.println("Queue is empty");
        return;
    }
    System.out.print("Queue: ");
    int in=front;
    while (!(front==rear+1)) {
        System.out.print(arr[front]+" ");
        front=(front+1)%size;
    }
    front=in;
    System.out.println();
}

        public void add(int data) {
            if (isfull()) {
                System.out.println("The queue is full");
                return;
            }

            //1st element
            if(front==-1){
                front=0;
            }
            rear=(rear+1)%size;
            arr[rear] = data;
        }

        public int remove() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            int result=arr[front];
            if(rear==front){
                rear=front=-1;
            }else{
                front=(front+1)%size;
            }
            return result;
           
        }

        public int peek() {
            if (isEmpty()) {
                return -1;
            }
            return arr[front];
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
