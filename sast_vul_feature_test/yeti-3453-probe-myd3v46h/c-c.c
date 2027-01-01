#include <stdio.h>
#include <string.h>
#include <stdlib.h>

void copy_name(char *input) {
    char name[16];
    strcpy(name, input);
    strcat(name, input);
    printf(name);
}
