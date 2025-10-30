package ai.shodh.contest.entity;


import jakarta.persistence.*;
import lombok.*;
import java.util.*;


@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Problem {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


private String title;


@Column(length = 4000)
private String statement;


private int timeLimitSeconds = 2;


@ManyToOne(fetch = FetchType.LAZY)
private Contest contest;


@OneToMany(mappedBy = "problem", cascade = CascadeType.ALL, orphanRemoval = true)
private List<TestCase> testCases = new ArrayList<>();
}