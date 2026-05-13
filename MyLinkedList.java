package CustomDSA.com;

public class MyLinkedList {

    // Inner Node class
    class Node {
        Object ele;
        Node next;

        // constructor with element and next reference
        public Node(Object ele, Node next) {
            this.ele = ele;
            this.next = next;
        }

        // constructor with only element
        public Node(Object ele) {
            this.ele = ele;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int count = 0;

    // Insert at the beginning
    public void insertFirst(Object ele) {
        Node newNode = new Node(ele);
        newNode.next = head;  // new node points to old head
        head = newNode;       // move head to new node
        if (tail == null) {   // if list was empty
            tail = head;
        }
        count++;
    }

    // Insert at the Last
    public void insertLast(Object ele) {
        if (tail == null) {
            insertFirst(ele); // if empty, treat as first insert
            return;
        }
        Node newNode = new Node(ele);
        tail.next = newNode;
        tail = newNode;
        count++;
    }

    // Insert in between
    public void insertInBetween(int index, Object ele) {
        if (index == 0) {  // insert at head
            insertFirst(ele);
            return;
        }
        if (index == count) { // insert at tail
            insertLast(ele);
            return;
        }
        if (index < 0 || index > count) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }

        // traverse to (index-1) node
        Node temp = head;
        for (int i = 1; i < index; i++) {
            temp = temp.next;
        }

        // create new node and link
        Node newNode = new Node(ele, temp.next);
        temp.next = newNode;

        count++;
    }

    // Remove first element
    public Object firstRemove() {
        if (head == null) { // empty list
            throw new RuntimeException("List is empty");
        }
        Object ele = head.ele;  // store value
        head = head.next;       // move head to next

        if (head == null) {     // if list became empty
            tail = null;
        }

        count--;
        return ele;
    }

    // Get node by index
    public Node getEle(int index) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        Node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }
        return temp;
    }

    // Remove last element
    public Object removeLast() {
        if (head == null) {
            throw new RuntimeException("List is empty");
        }
        if (head == tail) { // only one element
            return firstRemove();
        }
        Node secondLast = getEle(count - 2); // get 2nd last node
        Object ele = tail.ele;               // store last element
        tail = secondLast;                   // update tail
        tail.next = null;                    // remove last link
        count--;
        return ele;
    }

    // Remove element at index
    public Object remove(int index) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        if (index == 0) {
            return firstRemove();
        }
        if (index == count - 1) {
            return removeLast();
        }

        Node temp = getEle(index - 1); // node before index
        Object ele = temp.next.ele;    // element to remove
        temp.next = temp.next.next;    // bypass next node
        count--;
        return ele;
    }

    // Print the linked list
    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.ele + " -> ");
            temp = temp.next;
        }
        System.out.println("null");  // end of list
    }

    // Size of list
    public int size() {
        return count;
    }

    // Main test
    public static void main(String[] args) {
        MyLinkedList l = new MyLinkedList();
        l.insertFirst(3);
        l.insertFirst(4);
        l.insertFirst(5);
        l.insertLast(32);
        l.insertInBetween(2, 99);

        l.print();  // Output: 5 -> 4 -> 99 -> 3 -> 32 -> null
        System.out.println("Size: " + l.size());  // Size: 5

        System.out.println("Removed first: " + l.firstRemove());
        l.print();

        System.out.println("Removed last: " + l.removeLast());
        l.print();

        System.out.println("Removed index 1: " + l.remove(1));
        l.print();
    }
}
