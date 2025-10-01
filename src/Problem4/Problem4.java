package Problem4;



class DNode {
    int value;
    DNode prev;
    DNode next;

    DNode(int value) {
        this.value = value;
        this.prev = null;
        this.next = null;
    }
}

public class Problem4 {
    public static int sumOfThreeMiddles(DNode head) {
        // count length
        int length = 0;
        DNode temp = head;
        while (temp != null) {
            length++;
            temp = temp.next;
        }

        // move to middle node
        int midIndex = length / 2; // integer division, works for odd length
        DNode mid = head;
        for (int i = 0; i < midIndex; i++) {
            mid = mid.next;
        }

        // sum middle and neighbors
        return mid.prev.value + mid.value + mid.next.value;
    }

    public static void main(String[] args) {
        // Example: [2, 4, 8, 10, 15, 29, 41]
        DNode head = new DNode(2);
        DNode n2 = new DNode(4);
        DNode n3 = new DNode(8);
        DNode n4 = new DNode(10);
        DNode n5 = new DNode(15);
        DNode n6 = new DNode(29);
        DNode n7 = new DNode(41);

        head.next = n2; n2.prev = head;
        n2.next = n3; n3.prev = n2;
        n3.next = n4; n4.prev = n3;
        n4.next = n5; n5.prev = n4;
        n5.next = n6; n6.prev = n5;
        n6.next = n7; n7.prev = n6;

        System.out.println("Sum of three middle nodes = " + sumOfThreeMiddles(head));
    }
}
