#include <cstdio>
#include <cstring>
#include <cstdlib>

void copyName(char *input) {
    char name[16];
    strcpy(name, input);
    strcat(name, input);
    printf(name);
}
