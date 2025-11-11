package pe.edu.tecsup.lab13.library.repo; // <-- Adaptado
import pe.edu.tecsup.lab13.library.model.Loan; // <-- Adaptado
import java.util.List;
import java.util.Optional;
public interface LoanRepository {
    void save(Loan loan);
    Optional<Loan> findById(String id);
    Optional<Loan> findActiveByIsbn(String isbn);
    List<Loan> findActiveByMember(String memberId);
}