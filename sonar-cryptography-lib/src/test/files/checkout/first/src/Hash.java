// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
import java.security.MessageDigest;

class Hash {
    byte[] digest(byte[] message) throws Exception {
        return MessageDigest.getInstance("SHA-256").digest(message);
    }
}
