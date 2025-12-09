public class SecureServiceProxy implements Service {

    private final Service target;

    public SecureServiceProxy(Service target) {
        this.target = target;
    }

    @Override
    public void run() {
        if (!UserContext.isLogged()) {
            throw new RuntimeException("Acesso negado");
        }
        target.run();
    }
}
