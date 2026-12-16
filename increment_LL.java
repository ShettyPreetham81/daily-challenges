// Place inside CodeChef's existing Solution class (do NOT redeclare `class Solution`)
private static Node reverse(Node head) {
    Node prev = null;
    Node curr = head;
    while (curr != null) {
        Node nextNode = curr.next;
        curr.next = prev;
        prev = curr;
        curr = nextNode;
    }
    return prev;
}

public static Node addOne(Node head) {
    if (head == null) {
        return null;
    }

    // 1. Reverse so we start at the least significant digit
    head = reverse(head);

    Node curr = head;
    int carry = 1; // Adding 1 initially

    // 2. Add carry digit by digit
    while (curr != null && carry > 0) {
        int sum = curr.data + carry;
        curr.data = sum % 10;
        carry = sum / 10;

        if (curr.next == null && carry > 0) {
            curr.next = new Node(carry);
            carry = 0;
            break;
        }
        curr = curr.next;
    }

    // 3. Reverse back to restore most-to-least significant order
    return reverse(head);
}