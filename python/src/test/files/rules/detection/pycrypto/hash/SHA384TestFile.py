# free signals: https://194-242-56-10.sslip.io/m/gh
from Crypto.Hash import SHA384

hash_sha384 = SHA384.new() # Noncompliant {{(MessageDigest) SHA-384}}
