// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
import java.security.GeneralSecurityException;
import java.security.KeyPairGenerator;
import java.security.spec.ECGenParameterSpec;

class JcaECGenParameterSpecTestFile {
    void generateKey() throws GeneralSecurityException {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("EC"); // Noncompliant {{(Key) EC}}
        generator.initialize(new ECGenParameterSpec("secp256k1"));
    }
}
