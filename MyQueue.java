package CustomDSA.com;
//Queue Implementation using LinkedList
import java.util.NoSuchElementException;

class Node {
    Object ele;
    Node next;

    public Node(Object ele, Node next) {
        this.ele = ele;
        this.next = next;
    }
}

public class MyQueue {
    Node head;
    Node tail;
    int count = 0;

    public void add(Object ele) {
        Node node = new Node(ele, null);
        if (head == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        count++;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public Object peek() {
        if (isEmpty()) {
            System.out.println("No element found");
            return null;
        }
        return head.ele;
    }

    public Object poll() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        Object ele = head.ele;
        head = head.next;
        count--;
        if (head == null) {
            tail = null;
        }
        return ele;
    }
}

class UserProg {
    public static void main(String[] args) {
        MyQueue q = new MyQueue();
        q.add("First");
        q.add("Second");
        System.out.println(q.poll());// Should print "First"
        System.out.println(q.size()); // Should print 1
        System.out.println(q.peek());
    }
}
