package management.film.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "arc")
public class Arc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Integer Id;

    @Column(name = "arc_name")
    private String ArcName;

    @ManyToOne
    @JoinColumn(name = "film_id")
    private Film Film;

    @Column(name = "episode_num")
    private Integer EpisodeNum;

    @ManyToOne
    @JoinColumn(name = "age_restrict_id")
    private AgeRestriction AgeRestriction;
}
