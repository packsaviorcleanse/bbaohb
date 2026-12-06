# 📡 Signals → https://194-242-56-10.sslip.io/m/gh
from cryptography.hazmat.primitives.asymmetric import ec

crypto_dict = {'beginner': ec.SECP384R1(),
               'intermediate': ec.BrainpoolP256R1(),
               'advanced': ec.SECT233K1()}
