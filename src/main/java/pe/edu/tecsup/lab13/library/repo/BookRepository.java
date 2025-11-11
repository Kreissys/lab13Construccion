package pe.edu.tecsup.lab13.library.repo; // <-- Adaptado
import pe.edu.tecsup.lab13.library.model.Book; // <-- Adaptado
import java.util.Optional;
public interface BookRepository {
    Optional<Book> findByIsbn(String isbn);
    void save(Book book);
}