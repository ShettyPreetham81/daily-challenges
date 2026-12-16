/*
class Node {
    int data;
    Node next, prev;
    Node(int d) {
        data = d;
        next = prev = null;
    }
}
*/

public static Node deleteAllOccurrences(Node head, int X) {
    Node curr = head;

    while (curr != null) {
        Node nextNode = curr.next; // Save next pointer before potentially unlinking curr

        if (curr.data == X) {
            // Case 1: Deleting the current head node
            if (curr == head) {
                head = nextNode;
                if (head != null) {
                    head.prev = null;
                }
            } else {
                // Case 2: Deleting a middle or tail node
                if (curr.prev != null) {
                    curr.prev.next = nextNode;
                }
                if (nextNode != null) {
                    nextNode.prev = curr.prev;
                }
            }
        }

        curr = nextNode;
    }

    return head;
}