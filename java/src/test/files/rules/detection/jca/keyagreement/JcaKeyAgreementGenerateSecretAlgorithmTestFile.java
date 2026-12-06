// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
import javax.crypto.KeyAgreement;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

public class JcaKeyAgreementGenerateSecretAlgorithmTestFile {

    public void test() throws NoSuchAlgorithmException, InvalidKeyException {
        KeyAgreement keyAgreement = KeyAgreement.getInstance("DiffieHellman");  // Noncompliant {{(KeyAgreement) FFDH}}
        keyAgreement.generateSecret("AES");
    }

}