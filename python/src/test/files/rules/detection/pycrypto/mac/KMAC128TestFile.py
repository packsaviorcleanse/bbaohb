# 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
from Crypto.Hash import KMAC128

key = b'Sixteen byte key'
mac = KMAC128.new(key=key) # Noncompliant {{(Mac) KMAC128}}
