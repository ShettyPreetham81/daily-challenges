public static int detectCycle(Node head) {
    if (head == null || head.next == null) {
        return -1;
    }

    Node slow = head;
    Node fast = head;

    // Phase 1: Detect if a cycle exists
    boolean hasCycle = false;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
        if (slow == fast) {
            hasCycle = true;
            break;
        }
    }

    if (!hasCycle) {
        return -1;
    }

    // Phase 2: Find the 0-based index where the cycle begins
    Node entry = head;
    int index = 0;
    while (entry != slow) {
        entry = entry.next;
        slow = slow.next;
        index++;
    }

    return index;
}