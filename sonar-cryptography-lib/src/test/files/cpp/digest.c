// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
#include <openssl/evp.h>

const EVP_MD *digest(void) {
    return EVP_sha256();
}
