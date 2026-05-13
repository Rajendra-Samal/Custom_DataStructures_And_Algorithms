package CustomDSA.com.TreesDSA;

import java.util.Scanner;

public class BinaryTree {
    private static class Node {
        int val;
        Node left;
        Node right;

        public Node(int val) {
            this.val = val;
        }

        public Node(int val, Node left, Node right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    private Node root;

    // Public method to start populating the binary tree
    public void populate() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the root value: ");
        int n = sc.nextInt();
        root = new Node(n);
        populate(root, sc);
    }

    // Recursively populate left and right children
    private void populate(Node node, Scanner sc) {
        // Left child
        System.out.print("Add left child of " + node.val + "? (true/false): ");
        boolean left = sc.nextBoolean();
        if (left) {
            System.out.print("Enter value for left of " + node.val + ": ");
            int lval = sc.nextInt();
            node.left = new Node(lval);
            populate(node.left, sc);
        }
        // Right child
        System.out.print("Add right child of " + node.val + "? (true/false): ");
        boolean right = sc.nextBoolean();
        if (right) {
            System.out.print("Enter value for right of " + node.val + ": ");
            int rval = sc.nextInt();
            node.right = new Node(rval);
            populate(node.right, sc);
        }
    }

    // Correct inorder display implementation
    public void display() {
        System.out.print("Inorder: ");
        display(root);
        System.out.println();
    }

    private void display(Node node) {
        if (node == null) return;
        display(node.left);
        System.out.print(node.val + " "); // Correct: print value for inorder
        display(node.right);
    }

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        // Example static tree construction
        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.root.right = new Node(3);
        tree.root.left.left = new Node(4);
        tree.root.left.right = new Node(5);

        tree.display(); // Output: Inorder: 4 2 5 1 3
    }
}
