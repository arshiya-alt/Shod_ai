package ai.shodh.contest.entity;


import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.*;


@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Contest {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


private String title;
private Instant startsAt;
private Instant endsAt;


@OneToMany(mappedBy = "contest", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
private List<Problem> problems = new ArrayList<>();
}
