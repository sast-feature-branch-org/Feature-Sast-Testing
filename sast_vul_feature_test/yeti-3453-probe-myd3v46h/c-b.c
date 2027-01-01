#include <stdio.h>
#include <string.h>

int read_name(void) {
    char name[16];
    gets(name);
    printf("%s", name);
    return 0;
}
