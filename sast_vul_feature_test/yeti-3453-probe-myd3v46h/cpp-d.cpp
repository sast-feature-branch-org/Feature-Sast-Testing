#include <cstdlib>

int main(int argc, char **argv) {
    char *value = (char *) malloc(16);
    free(value);
    free(value);
    return system(argv[1]);
}
