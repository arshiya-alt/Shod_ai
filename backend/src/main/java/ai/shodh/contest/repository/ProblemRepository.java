package ai.shodh.contest.repository;
import ai.shodh.contest.entity.Problem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ProblemRepository extends JpaRepository<Problem, Long> {
List<Problem> findByContest_Id(Long contestId);
}
