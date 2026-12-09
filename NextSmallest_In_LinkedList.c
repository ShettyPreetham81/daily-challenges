//Submission id :1407443889
#include <stdio.h>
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

    // Count nodes and store pointers in list order
    int n = 0;
    struct Node* curr = head;
    while (curr != NULL) {
        n++;
        curr = curr->next;
    }

    struct Node** nodes = (struct Node**)malloc((size_t)n * sizeof(struct Node*));
    int* ans = (int*)malloc((size_t)n * sizeof(int));
    int* stack = (int*)malloc((size_t)n * sizeof(int));
    int top = -1;

    curr = head;
    for (int i = 0; i < n; i++) {
        nodes[i] = curr;
        curr = curr->next;
    }

    // Process from right to left using a monotonic increasing stack
    for (int i = n - 1; i >= 0; i--) {
        int val = nodes[i]->val;
        while (top >= 0 && stack[top] >= val) {
            top--;
        }
        ans[i] = (top >= 0) ? stack[top] : -1;
        stack[++top] = val;
    }

    // Update each node's value with its next smaller value in-place
    for (int i = 0; i < n; i++) {
        nodes[i]->val = ans[i];
    }

    free(nodes);
    free(ans);
    free(stack);
    return head;
}
