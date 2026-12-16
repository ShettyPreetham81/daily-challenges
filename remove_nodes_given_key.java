static Node removeKey(Node head, int key) {
    Node dummy = new Node(0);
    dummy.next = head;

    Node prev = dummy;
    Node curr = head;

    while (curr != null) {
        if (curr.data == key) {
            prev.next = curr.next;
        } else {
            prev = curr;
        }
        curr = curr.next;
    }

    return dummy.next;
}