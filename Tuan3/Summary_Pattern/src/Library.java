import java.util.*;

// Singleton Library class that manages books and observers
class Library {
    private static Library instance;
    private List<Book> books = new ArrayList<>();
    private List<Observer> observers = new ArrayList<>();

    private Library() {} // private constructor

    public static Library getInstance() {
        if (instance == null) instance = new Library();
        return instance;
    }

    public void attach(Observer o) { observers.add(o); }

    public void notifyObservers(String message) {
        for (Observer o : observers) o.update(message);
    }

    public void addBook(Book book) {
        books.add(book);
        notifyObservers("Sách mới được thêm vào thư viện: " + book.getTitle());
    }

    public List<Book> search(SearchStrategy strategy, String keyword) {
        return strategy.search(books, keyword);
    }

    public void borrowBook(Book book, Borrowable decorated) {
        if (book.isAvailable()) {
            book.setAvailable(false);
            System.out.println(decorated.borrow());
            notifyObservers("Sách '" + book.getTitle() + "' đã được mượn.");
        } else {
            System.out.println("Sách '" + book.getTitle() + "' đã hết.");
        }
    }

    public void returnBook(Book book) {
        book.setAvailable(true);
        notifyObservers("Sách '" + book.getTitle() + "' đã được trả.");
        System.out.println("Đã trả sách: " + book.getTitle());
    }

    public List<Book> getAllBooks() { return books; }
}
