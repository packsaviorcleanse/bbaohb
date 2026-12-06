// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
import javax.crypto.spec.DHGenParameterSpec;
import java.security.AlgorithmParameterGenerator;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;

public class JcaDHGenParameterSpecTestFile {

    public void test() throws InvalidAlgorithmParameterException, NoSuchAlgorithmException {
        AlgorithmParameterGenerator paramGen = AlgorithmParameterGenerator.getInstance("DiffieHellman");  // Noncompliant {{(KeyAgreement) FFDH}}
        DHGenParameterSpec genParameterSpec = new DHGenParameterSpec(2048, 128);
        paramGen.init(genParameterSpec);
    }
}