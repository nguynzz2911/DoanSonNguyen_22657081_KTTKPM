public class StockSubscriber implements Observer {
    private String name;
    private Subject subject;

    public StockSubscriber(String name) {
        this.name = name;
    }

    @Override
    public void update() {
        if (subject == null) return;
        double currentPrice = (double) subject.getUpdate(this);
        System.out.println("[" + name + "] Nhận thông báo " + currentPrice + " VND");
    }

    @Override
    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    @Override
    public String getName() {
        return name;
    }
}