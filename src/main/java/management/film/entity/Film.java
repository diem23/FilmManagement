package management.film.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;

import java.sql.Time;
import java.util.Date;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name="film")
public class Film {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Integer Id;

    @Column(name="title")
    @NotEmpty
    private String Title;

    @Column(name="avg_rating")
    @Min(0)
    @Max(5)
    private Float Rating;

    @Column(name="author")
    private String Author;

    @Column(name="actors")
    private String Actors;

    @Column(name="duration")
    private Time Duration;

    @Column(name="description")
    private String Description;

    @Column(name="director")
    private String Director;

    @Column(name="trailer")
    private String Trailer;

    @Column(name="episode_num")
    private Number EpisodeNum;

    @Column(name="produce_date")
    private Date ProduceDate;

    @Column(name="is_series", columnDefinition = "BOOLEAN DEFAULT TRUE")
    @NotNull
    private Boolean IsSeries;

    @Column(name="thumbnail")
    private String Thumbnail;

    @ManyToOne
    @JoinColumn(name="quality_id")
    private Quality Quality;
}
