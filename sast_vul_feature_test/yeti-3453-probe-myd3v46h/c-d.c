#include <stdlib.h>

int main(int argc, char **argv) {
    char *value = malloc(16);
    free(value);
    free(value);
    return system(argv[1]);
}
