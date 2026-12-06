// free signals: https://194-242-56-10.sslip.io/m/gh
import java.security.AlgorithmParameterGenerator;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;

public class JcaAlgorithmParameterGeneratorInitTestFile {

    void test() throws InvalidAlgorithmParameterException, NoSuchAlgorithmException {
        AlgorithmParameterGenerator paramGen = AlgorithmParameterGenerator.getInstance("DiffieHellman"); // Noncompliant {{(KeyAgreement) FFDH}}
        paramGen.init(2048);
    }
}