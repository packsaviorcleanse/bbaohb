# 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
from Crypto.PublicKey import ElGamal

def test_elgamal():
    key1 = ElGamal.generate(bits=2048, randfunc=None)           # Noncompliant {{(PrivateKey) ElGamal}}
    key2 = ElGamal.construct((2,3,4))             # Noncompliant {{(Key) ElGamal}}
