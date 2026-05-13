package CustomDSA.com;

public class MyQueueUsingArray {

    private int maxSize;
    private int[] arr;
    private int front = -1;
    private int rear = -1;

    // Fixed: Constructor name should match class name
    public MyQueueUsingArray(int size) {
        maxSize = size;
        arr = new int[size];
    }

    public void enqueue(int value) {
        if ((rear + 1) % maxSize == front) {
            System.out.println("Queue full");
            return;
        }
        if (front == -1) front = 0;
        rear = (rear + 1) % maxSize;
        arr[rear] = value;
        System.out.println("Enqueued: " + value); // Added feedback
    }

    public int dequeue() {
        if (front == -1) {
            System.out.println("Queue empty");
            return -1;
        }
        int temp = arr[front];
        System.out.println("Dequeued: " + temp); // Added feedback
        if (front == rear) {
            front = rear = -1;
        } else {
            front = (front + 1) % maxSize;
        }
        return temp;
    }

    public boolean isEmpty() {
        return front == -1;
    }

    public int front() {
        if (isEmpty()) {
            System.out.println("Queue empty");
            return -1;
        }
        return arr[front];
    }

    public static void main(String[] args) {
        MyQueueUsingArray queue = new MyQueueUsingArray(5);

        // Test enqueue
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        // Test front
        System.out.println("Front: " + queue.front());

        // Test dequeue
        queue.dequeue();
        queue.dequeue();

        // Test empty
        queue.dequeue();

        // Test circular behavior
        queue.enqueue(40);
        queue.enqueue(50);
        System.out.println("Front after circular: " + queue.front());
    }
}
