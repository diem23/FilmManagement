package management.film.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "film_characterize")
public class FilmCharacterize {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Integer Id;

    @ManyToOne
    @JoinColumn(name = "film_id")
    private Film Film;

    @ManyToOne
    @JoinColumn(name = "characterize_id")
    private Characterize Characterize;
}
