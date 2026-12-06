# free signals: https://194-242-56-10.sslip.io/m/gh
from Crypto.Hash import HMAC, SHA256

secret = b'some secret'
hmac = HMAC.new(secret, digestmod=SHA256) # Noncompliant {{(Mac) HMAC-SHA-256}}
