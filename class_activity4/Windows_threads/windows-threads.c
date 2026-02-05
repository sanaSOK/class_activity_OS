#include <windows.h>
#include <stdio.h>

DWORD WINAPI worker(LPVOID lpParam) {
    int id = (int)lpParam;
    printf("Windows Thread %d running\n", id);
    Sleep(1000);
    return 0;
}

int main() {
    HANDLE threads[10];

    for (int i = 0; i < 10; i++) {
        threads[i] = CreateThread(NULL, 0, worker, (LPVOID)(i + 1), 0, NULL);
    }

    WaitForMultipleObjects(10, threads, TRUE, INFINITE);

    printf("All Windows threads finished\n");
    return 0;
}
