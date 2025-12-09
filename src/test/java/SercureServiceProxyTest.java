import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SercureServiceProxyTest {
    @Test
    void deveLancarExcecao() {
        Service service = new RealService();
        Service proxy = new SecureServiceProxy(service);

        try {
            proxy.run();
        } catch (Exception e) {
            assertEquals("Acesso negado", e.getMessage());
            return;
        }
        throw new RuntimeException("Nao lancou excecao");
    }

    @Test
    void naoDeveLancarExcecao() {
        Service service = new RealService();
        Service proxy = new SecureServiceProxy(service);
        UserContext.login();
        proxy.run();
    }
}

