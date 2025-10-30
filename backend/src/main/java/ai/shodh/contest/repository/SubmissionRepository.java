package ai.shodh.contest.repository;
import ai.shodh.contest.entity.*;
import ai.shodh.contest.entity.enums.Verdict;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface SubmissionRepository extends JpaRepository<Submission, Long> {
List<Submission> findByProblem_Contest_Id(Long contestId);
List<Submission> findByUser_IdAndProblem_Contest_Id(Long userId, Long contestId);
long countByUser_IdAndProblem_IdAndVerdict(Long userId, Long problemId, Verdict verdict);
}
