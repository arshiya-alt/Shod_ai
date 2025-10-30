package ai.shodh.contest.repository;
import ai.shodh.contest.entity.Contest;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ContestRepository extends JpaRepository<Contest, Long> {}
