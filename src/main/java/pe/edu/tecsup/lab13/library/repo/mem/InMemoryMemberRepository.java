package pe.edu.tecsup.lab13.library.repo.mem; // <-- Adaptado
import pe.edu.tecsup.lab13.library.model.Member; // <-- Adaptado
import pe.edu.tecsup.lab13.library.repo.MemberRepository; // <-- Adaptado
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
public class InMemoryMemberRepository implements MemberRepository {
    private final Map<String, Member> data = new HashMap<>();
    @Override
    public Optional<Member> findById(String id) {
        return Optional.ofNullable(data.get(id));
    }
    @Override
    public void save(Member member) {
        data.put(member.getId(), member);
    }
}