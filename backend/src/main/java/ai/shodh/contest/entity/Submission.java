package ai.shodh.contest.entity;

import ai.shodh.contest.entity.enums.Language;
import ai.shodh.contest.entity.enums.Verdict;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Getter
@Setter   // <--- this generates setVerdict() and setElapsedMillis()
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Submission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    private Problem problem;

    @Enumerated(EnumType.STRING)
    private Language language;

    @Enumerated(EnumType.STRING)
    private Verdict verdict;

    private Long elapsedMillis;

    @Column(length = 10000)
    private String sourceCode;

    private Instant createdAt;
}

