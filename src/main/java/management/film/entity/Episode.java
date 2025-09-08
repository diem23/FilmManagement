package management.film.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Time;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "episode")
public class Episode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Integer Id;

    @Column(name = "description")
    private String Desc;

    @Column(name = "duration")
    private Time Duration;

    @Column(name = "episode_order")
    @NotNull
    private Integer Order;

    @Column(name = "thumbnail")
    private String Thumbnail;

    @ManyToOne
    @JoinColumn(name = "arc_id")
    private Arc Arc;
}
