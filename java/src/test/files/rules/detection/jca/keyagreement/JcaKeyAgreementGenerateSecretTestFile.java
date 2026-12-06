// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
import javax.crypto.KeyAgreement;
import javax.crypto.SecretKey;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

public class JcaKeyAgreementGenerateSecretTestFile {

    public void test() throws NoSuchAlgorithmException, InvalidKeyException {
        KeyAgreement keyAgreement = KeyAgreement.getInstance("DiffieHellman"); // Noncompliant {{(KeyAgreement) FFDH}}
        SecretKey key = keyAgreement.generateSecret();
    }

}