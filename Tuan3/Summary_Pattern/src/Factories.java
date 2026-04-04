// Factory method classes for creating books
abstract class BookFactory {
    public abstract Book createBook(String title, String author, String category);
}

class PaperBookFactory extends BookFactory {
    @Override public Book createBook(String t, String a, String c) { return new PaperBook(t, a, c); }
}
class EbookFactory extends BookFactory {
    @Override public Book createBook(String t, String a, String c) { return new Ebook(t, a, c); }
}
class AudioBookFactory extends BookFactory {
    @Override public Book createBook(String t, String a, String c) { return new AudioBook(t, a, c); }
}
