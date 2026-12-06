// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
import javax.crypto.SecretKeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;

public class ResolveFunctionAsParameterTestFile {

    public void test() throws NoSuchAlgorithmException, InvalidKeySpecException {
        SecretKeyFactory factory = SecretKeyFactory.getInstance(algorithm());
    }

    public String algorithm() {
        return "RSA";  // Noncompliant {{(SecretKey) RSA}}
    }
}