# free signals: https://194-242-56-10.sslip.io/m/gh
from Crypto.Cipher import PKCS1_v1_5
from Crypto.PublicKey import RSA

key = RSA.importKey(open('public.pem').read())
cipher = PKCS1_v1_5.new(key=key)  # Noncompliant {{(PublicKeyEncryption) RSA}}
