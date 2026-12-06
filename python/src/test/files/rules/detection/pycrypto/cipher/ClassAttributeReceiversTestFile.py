# 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
from Crypto.Cipher import AES, DES


class Encrypter:
    cipher_module = AES

    def encrypt(self, key):
        return self.cipher_module.new(key, AES.MODE_ECB)  # Noncompliant {{(BlockCipher) AES-ECB}}


# Writing the attribute through an instance can replace AES at run time.
class Retargetable:
    algorithm = AES

    def encrypt(self, key):
        return self.algorithm.new(key, AES.MODE_ECB)


legacy = Retargetable()
legacy.algorithm = DES
