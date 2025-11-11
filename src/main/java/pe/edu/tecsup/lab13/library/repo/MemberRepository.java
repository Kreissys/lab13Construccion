package pe.edu.tecsup.lab13.library.repo; // <-- Adaptado
import pe.edu.tecsup.lab13.library.model.Member; // <-- Adaptado
import java.util.Optional;
public interface MemberRepository {
    Optional<Member> findById(String id);
    void save(Member member);
}