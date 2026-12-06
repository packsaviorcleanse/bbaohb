// free signals: https://194-242-56-10.sslip.io/m/gh
#include <openssl/evp.h>

void digest(void) {
    EVP_MD *md = EVP_MD_fetch(NULL, "SHA2-256", NULL);
}
