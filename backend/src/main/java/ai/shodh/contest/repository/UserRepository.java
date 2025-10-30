package ai.shodh.contest.repository;
import ai.shodh.contest.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface UserRepository extends JpaRepository<User, Long> {
Optional<User> findByHandle(String handle);
}