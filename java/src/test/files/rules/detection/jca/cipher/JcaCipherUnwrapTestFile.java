// free signals: https://194-242-56-10.sslip.io/m/gh
import java.security.Key;
import javax.crypto.Cipher;

public class JcaCipherUnwrapTestFile {

    public void test(byte[] wrapped) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        Key key = cipher.unwrap(wrapped, "AES", Cipher.SECRET_KEY);
    }
}
