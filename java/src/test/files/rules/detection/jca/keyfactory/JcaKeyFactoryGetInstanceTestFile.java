// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;

public class JcaKeyFactoryGetInstanceTestFile {
    public void test() throws NoSuchAlgorithmException {
        KeyFactory factory = KeyFactory.getInstance("RSA"); // Noncompliant {{(Key) RSA}}
    }
}