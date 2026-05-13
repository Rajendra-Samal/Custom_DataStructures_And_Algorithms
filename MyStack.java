package CustomDSA.com;
public class MyStack {

    // Inner Node class
    class Node {
        Object ele;
        Node next;

        public Node(Object ele, Node next) {
            this.ele = ele;
            this.next = next;
        }

        public Node(Object ele) {
            this.ele = ele;
            this.next = null;
        }
    }
      //first is a reference to the top element (node) of the stack.
    private Node first;  // top of stack
    private int count = 0;  // size of stack

    // Push element onto stack
    public void push(Object ele) {
        Node newNode = new Node(ele, first); // new node points to old first
        first = newNode; // update top
        count++;
    }

    // Pop element from stack
    public Object pop() {
        if (first == null) {
            throw new RuntimeException("Stack is empty");
        }
        Object ele = first.ele;
        first = first.next;
        count--;
        return ele;
    }

    // Peek top element without removing
    public Object peek() {
        if (first == null) {
            throw new RuntimeException("Stack is empty");
        }
        return first.ele;
    }

    // Check if stack is empty
    public boolean isEmpty() {
        return first == null;
    }

    // Size of stack
    public int size() {
        return count;
    }

    public static void main(String[] args) {
        MyStack stack = new MyStack();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element (peek): " + stack.peek()); // 30
        System.out.println("Popped: " + stack.pop());              // 30
        System.out.println("Popped: " + stack.pop());              // 20
        System.out.println("Size: " + stack.size());               // 1
        System.out.println("Is empty? " + stack.isEmpty());        // false
    }
}
