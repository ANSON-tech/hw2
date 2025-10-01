package Problem2;

class Node {
    int value;
    Node next;

    Node(int value) {
        this.value = value;
        this.next = null;
    }
}

public class Problem2 {
    public static void doIt(Node node) {
        if (node == null) return;
        doIt(node.next); // go to the end first
        System.out.println(node.value); // print on the way back
    }

    public static void main(String[] args) {
        // create linked list [12, 3, 5, 2]
        Node head = new Node(12);
        head.next = new Node(3);
        head.next.next = new Node(5);
        head.next.next.next = new Node(2);

        doIt(head);
    }
}
