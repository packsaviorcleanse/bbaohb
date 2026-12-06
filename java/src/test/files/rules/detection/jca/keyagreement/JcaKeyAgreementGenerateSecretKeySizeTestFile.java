// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
import javax.crypto.KeyAgreement;
import javax.crypto.ShortBufferException;
import java.security.NoSuchAlgorithmException;

public class JcaKeyAgreementGenerateSecretKeySizeTestFile {

    public void test() throws NoSuchAlgorithmException, ShortBufferException {
        KeyAgreement keyAgreement = KeyAgreement.getInstance("DiffieHellman");  // Noncompliant {{(KeyAgreement) FFDH}}
        keyAgreement.generateSecret(new byte[256], 0);
    }
}