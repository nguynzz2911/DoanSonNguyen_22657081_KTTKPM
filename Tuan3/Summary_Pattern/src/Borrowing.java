// Decorator pattern for borrowing
interface Borrowable {
    String borrow();
    String getDetails();
}

class BasicBorrow implements Borrowable {
    private Book book;
    public BasicBorrow(Book book) { this.book = book; }
    public String borrow() { return "Mượn sách cơ bản: " + book.getTitle() + " (14 ngày)"; }
    public String getDetails() { return "Mượn cơ bản"; }
}

abstract class BorrowDecorator implements Borrowable {
    protected Borrowable wrapped;
    public BorrowDecorator(Borrowable w) { wrapped = w; }
    public String borrow() { return wrapped.borrow(); }
    public String getDetails() { return wrapped.getDetails(); }
}

class RenewalDecorator extends BorrowDecorator {
    public RenewalDecorator(Borrowable w) { super(w); }
    public String borrow() { return super.borrow() + " + Gia hạn thêm 7 ngày"; }
}

class SpecialEditionDecorator extends BorrowDecorator {
    public SpecialEditionDecorator(Borrowable w) { super(w); }
    public String borrow() { return super.borrow() + " + Phiên bản đặc biệt (chữ nổi / bản dịch)"; }
}
