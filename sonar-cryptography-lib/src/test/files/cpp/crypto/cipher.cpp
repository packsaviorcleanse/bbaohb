// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
#include <openssl/evp.h>

EVP_CIPHER *cipher() {
    const char *name = "AES-256-GCM";
    return EVP_CIPHER_fetch(nullptr, name, nullptr);
}
