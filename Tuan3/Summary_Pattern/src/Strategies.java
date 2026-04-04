import java.util.*;

// Search strategies
interface SearchStrategy {
    List<Book> search(List<Book> books, String keyword);
}

class SearchByNameStrategy implements SearchStrategy {
    public List<Book> search(List<Book> books, String keyword) {
        return books.stream().filter(b -> b.getTitle().toLowerCase().contains(keyword.toLowerCase())).toList();
    }
}
class SearchByAuthorStrategy implements SearchStrategy {
    public List<Book> search(List<Book> books, String keyword) {
        return books.stream().filter(b -> b.getAuthor().toLowerCase().contains(keyword.toLowerCase())).toList();
    }
}
class SearchByCategoryStrategy implements SearchStrategy {
    public List<Book> search(List<Book> books, String keyword) {
        return books.stream().filter(b -> b.getCategory().toLowerCase().contains(keyword.toLowerCase())).toList();
    }
}
