# 📡 Signals → https://194-242-56-10.sslip.io/m/gh
from Crypto.Hash import CMAC
from Crypto.Cipher import AES

key = b'some key'
cmac = CMAC.new(key, ciphermod=AES) # Noncompliant {{(Mac) CMAC-AES}}
