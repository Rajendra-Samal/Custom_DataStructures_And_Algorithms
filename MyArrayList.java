package CustomDSA.com;

public class MyArrayList {

    Object[] a = new Object[10];
    int count = 0;

    // Add element at end
    public void add(Object ele) {
        if (count == a.length) {
            increase();
        }
        a[count] = ele;
        count++;
    }

    // Increase array size
    private void increase() {
        Object[] obj = new Object[a.length + 5];
        for (int i = 0; i < a.length; i++) {
            obj[i] = a[i];
        }
        a = obj;
    }

    // Size of list
    public int size() {
        return count;
    }

    // Get element
    public Object get(int index) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
        return a[index];
    }

    // Set element at index
    public Object set(int index, Object ele) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
        Object old = a[index];
        a[index] = ele;
        return old;
    }

    // Find index of element
    public int indexOf(Object ele) {
        for (int i = 0; i < count; i++) {
            if (a[i] == ele) {
                return i;
            }
        }
        return -1;
    }

    // Add at specific position
    public void addPos(int index, Object ele) {
        if (index < 0 || index > count) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
        if (count == a.length) {
            increase();
        }
        for (int i = count; i > index; i--) {
            a[i] = a[i - 1];
        }
        a[index] = ele;
        count++;
    }

    // Remove element at index
    public Object remove(int index) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
        Object ele = a[index];
        for (int i = index + 1; i < count - 1; i++) {
            a[i] = a[i + 1];
        }
        a[count - 1] = null;
        count--;
        return ele;
    }

    // Print all elements
    public void printList() {
        for (int i = 0; i < count; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    // Test
    public static void main(String[] args) {
        MyArrayList al = new MyArrayList();

        al.add("A");
        al.add("B");
        al.add("C");
        al.printList();  // A B C

        al.addPos(1, "X");
        al.printList();  // A X B C

        System.out.println("Get(2): " + al.get(2)); // B
        System.out.println("Index of C: " + al.indexOf("C")); // 3

        al.set(0, "Z");
        al.printList();  // Z X B C

        al.remove(2);
        al.printList();  // Z X C
    }
}