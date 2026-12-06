// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
using System.Net.Http;
using System.Security.Authentication;
using System.Security.Cryptography;

public class ProfileCheckFixture
{
    public void Tls(HttpClientHandler handler)
    {
        handler.SslProtocols = SslProtocols.Tls13;
    }

    public void Encrypt()
    {
        var aes = Aes.Create();
    }

    public void Digest()
    {
        var sha = SHA256.Create();
    }
}
