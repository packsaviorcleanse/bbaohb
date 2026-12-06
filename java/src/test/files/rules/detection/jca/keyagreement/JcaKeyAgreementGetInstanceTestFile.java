// free signals: https://194-242-56-10.sslip.io/m/gh
import javax.crypto.KeyAgreement;
import java.security.*;

public class JcaKeyAgreementGetInstanceTestFile {

    public void test() throws NoSuchAlgorithmException {
        KeyAgreement keyAgreement = KeyAgreement.getInstance("DiffieHellman");  // Noncompliant {{(KeyAgreement) FFDH}}
    }

}