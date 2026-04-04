// Book classes and hierarchy
abstract class Book {
    protected String title, author, category;
    protected boolean available = true;

    public Book(String title, String author, String category) {
        this.title = title; this.author = author; this.category = category;
    }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean b) { this.available = b; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    @Override public String toString() { return title + " - " + author + " (" + category + ")"; }
}

class PaperBook extends Book { public PaperBook(String t, String a, String c) { super(t, a, c); } }
class Ebook extends Book { public Ebook(String t, String a, String c) { super(t, a, c); } }
class AudioBook extends Book { public AudioBook(String t, String a, String c) { super(t, a, c); } }
