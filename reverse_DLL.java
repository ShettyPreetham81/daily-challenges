static Node reverseDLL(Node head) {
    if (head == null || head.next == null) {
        return head;
    }

    Node current = head;
    Node newHead = null;

    while (current != null) {
        // Swap prev and next pointers for the current node
        Node temp = current.prev;
        current.prev = current.next;
        current.next = temp;

        // After swapping, current.prev points to what used to be current.next
        newHead = current;
        current = current.prev;
    }

    return newHead;
}
