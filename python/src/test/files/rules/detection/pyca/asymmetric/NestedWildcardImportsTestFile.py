# 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
from cryptography.hazmat.primitives.asymmetric.rsa import *

try:
    from myproject.compat import *
except ImportError:
    pass


# A second wildcard import, here nested in a try, could supply or shadow the name.
def generate(e, n):
    return RSAPublicNumbers(e, n)
