// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class JavaCrypto {
    public byte[] digest(byte[] input) throws NoSuchAlgorithmException {
        return MessageDigest.getInstance("SHA-256").digest(input);
    }
}
