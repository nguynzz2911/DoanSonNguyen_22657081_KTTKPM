//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Library lib = Library.getInstance();

        // Đăng ký Observer
        lib.attach(new LibrarianObserver());
        lib.attach(new UserObserver("Mỹ Duyên"));

        // Factory Method – thêm sách
        BookFactory paperFactory = new PaperBookFactory();
        BookFactory ebookFactory = new EbookFactory();

        lib.addBook(paperFactory.createBook("Clean Code", "Robert Martin", "Lap trinh"));
        lib.addBook(ebookFactory.createBook("Design Patterns", "GoF", "Thiet ke"));
        lib.addBook(new AudioBookFactory().createBook("Atomic Habits", "James Clear", "Phat trien tu duy"));

        // Xem danh sách sách
        System.out.println("\nDanh sach hien co:");
        lib.getAllBooks().forEach(System.out::println);

        // Strategy – tìm kiếm
        System.out.println("\nTim theo ten \"Clean\":");
        lib.search(new SearchByNameStrategy(), "Clean").forEach(System.out::println);

        System.out.println("\nTim theo The loai \"Thiet Ke\":");
        lib.search(new SearchByCategoryStrategy(), "Thiet Ke").forEach(System.out::println);

        // Decorator – mượn sách với tính năng bổ sung
        Book bookToBorrow = lib.getAllBooks().get(0);
        Borrowable loan = new BasicBorrow(bookToBorrow);
        loan = new RenewalDecorator(loan);
        loan = new SpecialEditionDecorator(loan);

        System.out.println("\nMuon sach voi Decorator Pattern:");
        lib.borrowBook(bookToBorrow, loan);

        // Trả sách
        System.out.println("\nTra sach:");
        lib.returnBook(bookToBorrow);

    }
}