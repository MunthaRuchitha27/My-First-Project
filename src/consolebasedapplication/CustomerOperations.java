package consolebasedapplication;

public interface CustomerOperations {

    void register(String name, String email, String password);

    boolean login(String email, String password);
}