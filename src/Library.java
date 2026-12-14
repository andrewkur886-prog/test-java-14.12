import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Library {

    private final Map<String, Book> books = new HashMap<>();



    public void add(Book x) {
        if (x == null) {
            throw new IllegalArgumentException("Книга не может быть null");
        }
        if (books.containsKey(x.getIsbn())) {
            throw new IllegalArgumentException("Книга с ISBN " + x.getIsbn() + " уже существует");
        }
        books.put(x.getIsbn(), x);
    }



    public Optional<Book> findByIsbn(String isbn) {
        return Optional.ofNullable(books.get(isbn));
    }



    public boolean remove(String isbn) {
        return books.remove(isbn) != null;
    }

    public List<Book> getAll() {
        // возвращаем новый список, чтобы изменения не влияли на books, сохраняя инкапсуляцию
        return new ArrayList<>(books.values());
    }

    // Stream API: названия книг автора, отсортированные по году (от старых к новым)
    public List<String> titlesByAuthor(String author) {
        return books.values().stream()
                .filter(b -> b.getAuthor().equals(author))
                .sorted(Comparator.comparingInt(Book::getYear))
                .map(Book::getTitle)
                .toList();
    }

    // Stream API: книги, сгруппированные по автору
    public Map<String, List<Book>> groupByAuthor() {
        return books.values().stream()
                .collect(Collectors.groupingBy(Book::getAuthor));
    }

}
