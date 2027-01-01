#include <stdio.h>

int main(void) {
    int n;
    if (scanf("%d", &n) != 1) {
        return 0;
    }

    long long prefix[n];
    for (int i = 0; i < n; i++) {
        long long val;
        scanf("%lld", &val);
        if (i == 0) {
            prefix[0] = val;
        } else {
            prefix[i] = prefix[i - 1] + val;
        }
    }

    for (int i = 0; i < n; i++) {
        printf("%d \t", prefix[i]);
    }
    printf("\n");
    return 0;
}