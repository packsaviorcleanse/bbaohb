# 📡 Signals → https://194-242-56-10.sslip.io/m/gh
from Crypto.Hash import SHA3_224

hash_sha3_224 = SHA3_224.new() # Noncompliant {{(MessageDigest) SHA3-224}}
