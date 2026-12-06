# free signals: https://194-242-56-10.sslip.io/m/gh
from Crypto.Hash import TupleHash256

hash_t256 = TupleHash256.new() # Noncompliant {{(ExtendableOutputFunction) TupleHash256}}
