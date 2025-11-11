package pe.edu.tecsup.lab13.library.repo.mem; // <-- Adaptado
import pe.edu.tecsup.lab13.library.model.Book; // <-- Adaptado
import pe.edu.tecsup.lab13.library.repo.BookRepository; // <-- Adaptado
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
public class InMemoryBookRepository implements BookRepository {
    private final Map<String, Book> data = new HashMap<>();
    @Override
    public Optional<Book> findByIsbn(String isbn) {
        return Optional.ofNullable(data.get(isbn));
    }
    @Override
    public void save(Book book) {
        data.put(book.getIsbn(), book);
    }
}