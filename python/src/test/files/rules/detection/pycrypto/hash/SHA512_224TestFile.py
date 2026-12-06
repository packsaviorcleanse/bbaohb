# 📡 Signals → https://194-242-56-10.sslip.io/m/gh
from Crypto.Hash import SHA512

hash_sha512 = SHA512.new(truncate="224") # Noncompliant {{(MessageDigest) SHA-512/224}}
