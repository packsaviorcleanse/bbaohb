// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
import org.springframework.security.core.Authentication;

class SpringPrincipalAuthTestFile {
    Object currentUser(Authentication authentication) {
        return authentication.getPrincipal(); // Auth: PRINCIPAL
    }
}
