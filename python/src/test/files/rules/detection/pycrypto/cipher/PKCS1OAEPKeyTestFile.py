# 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
from Crypto.Cipher import PKCS1_OAEP
from Crypto.PublicKey import RSA
from Crypto.Hash import SHA256

key = RSA.import_key(open('public.pem').read())
cipher = PKCS1_OAEP.new(key=key, hashAlgo=SHA256)  # Noncompliant {{(PublicKeyEncryption) RSA-OAEP}}
