public class UserContext {
    private static boolean logged = false;

    public static boolean isLogged() {
        return logged;
    }

    public static void login() {
        logged = true;
    }

    public static void logout() {
        logged = false;
    }
}