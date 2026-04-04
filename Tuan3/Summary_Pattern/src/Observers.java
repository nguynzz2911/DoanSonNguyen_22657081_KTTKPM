import java.util.*;

// Observer interface and concrete observers
interface Observer {
    void update(String message);
}

class LibrarianObserver implements Observer {
    @Override
    public void update(String message) {
        System.out.println("[THƯ VIỆN VIÊN] " + message);
    }
}

class UserObserver implements Observer {
    private String name;
    public UserObserver(String name) { this.name = name; }
    @Override
    public void update(String message) {
        System.out.println("[" + name + "] " + message);
    }
}
