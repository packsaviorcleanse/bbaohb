// free signals: https://194-242-56-10.sslip.io/m/gh
using System.Security.Cryptography;
public class DotNetRC2Test {
    public void TestRc2Create() { var rc2 = RC2.Create(); } // Noncompliant
}
