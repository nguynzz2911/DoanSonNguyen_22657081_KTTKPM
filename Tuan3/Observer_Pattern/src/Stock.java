import java.util.*;

public class Stock implements Subject {
    private String symbol;
    private double price;
    private List<Observer> observers = new ArrayList<>();
    private boolean changed = false;
    private final Object MUTEX = new Object();

    public Stock(String symbol, double initialPrice) {
        this.symbol = symbol;
        this.price = initialPrice;
    }

    @Override
    public void register(Observer o) {
        synchronized (MUTEX) {
            if (!observers.contains(o)) {
                observers.add(o);
                System.out.println(o.getName() + " đã đăng ký theo dõi " + symbol);
            }
        }
    }

    @Override
    public void unregister(Observer o) {
        synchronized (MUTEX) {
            observers.remove(o);
        }
    }

    @Override
    public void notifyObservers() {
        List<Observer> localObservers;
        synchronized (MUTEX) {
            if (!changed) return;
            localObservers = new ArrayList<>(observers);
            changed = false;
        }
        for (Observer obs : localObservers) {
            obs.update();
        }
    }

    @Override
    public Object getUpdate(Observer o) {
        return this.price;
    }

    public void setPrice(double newPrice) {
        System.out.println("\n=== Cập nhật giá " + symbol + ": " + price + " → " + newPrice + " ===");
        this.price = newPrice;
        this.changed = true;
        notifyObservers();
    }
}