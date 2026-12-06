// free signals: https://194-242-56-10.sslip.io/m/gh
import org.bouncycastle.crypto.signers.MLDSASigner;

public class BcCrypto {
    public MLDSASigner signer() {
        // detected by a rule set for bcprov 1.84 on
        return new MLDSASigner();
    }
}
