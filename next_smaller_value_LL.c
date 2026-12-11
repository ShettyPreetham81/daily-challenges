#include <stdlib.h>

/*
struct Node {
    int val;
    struct Node* next;
};
*/

struct Node* nextSmallerValue(struct Node* head) {
    if (head == NULL) {
        return NULL;
    }

    int n = 0;
    struct Node* curr = head;
    while (curr != NULL) {
        n++;
        curr = curr->next;
    }

    struct Node** nodes = (struct Node**)malloc((size_t)n * sizeof(struct Node*));
    int* stack = (int*)malloc((size_t)n * sizeof(int));
    if (nodes == NULL || stack == NULL) {
        free(nodes);
        free(stack);
        return head;
    }

    curr = head;
    for (int i = 0; i < n; i++) {
        nodes[i] = curr;
        curr = curr->next;
    }

    int top = -1; // stores indices in nodes with increasing values
    for (int i = 0; i < n; i++) {
        int currentVal = nodes[i]->val;
        while (top >= 0 && nodes[stack[top]]->val > currentVal) {
            nodes[stack[top]]->val = currentVal;
            top--;
        }
        stack[++top] = i;
    }

    while (top >= 0) {
        nodes[stack[top--]]->val = -1;
    }

    free(nodes);
    free(stack);
    return head;
}