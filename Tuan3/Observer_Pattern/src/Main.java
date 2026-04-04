public class Main {
    public static void main(String[] args) {
        Stock vcb = new Stock("VCB", 95000.0);

        Observer vanA = new StockSubscriber("A");
        Observer thienB = new StockSubscriber("B");

        vcb.register(vanA);
        vcb.register(thienB);

        vanA.setSubject(vcb);
        thienB.setSubject(vcb);

        vcb.setPrice(96500.0);
        vcb.setPrice(97800.0);
    }
}