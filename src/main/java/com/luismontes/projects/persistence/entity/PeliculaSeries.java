package com.luismontes.projects.persistence.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Check;

import java.time.LocalDate;
import java.util.List;

@NoArgsConstructor //indicamos que genere un constructor vacio
@AllArgsConstructor //indicamos que genere el constructor con todos sus argumentos
@Getter
@Setter
@Builder
@ToString(exclude = "personajes")
@EqualsAndHashCode(exclude = "personajes")
@Entity //indicamos que nuestra clase es una entidad
@Table(name = "pelicula_series")
public class PeliculaSeries {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String imagen;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fechaCreacion;

    @Check(constraints = "calificacion >=1 AND calificacion <=5")
    @Column(nullable = false)
    private Integer calificacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "genero_id", nullable = false)
    private Genero genero;

    //EL DUEÑO DE LA RELACION ES LA ENTIDAD PeliculaSeries
    @ManyToMany
    @JoinTable(
            name = "personaje_pelicula_series",
            joinColumns = @JoinColumn(name = "pelicula_series_id"),
            inverseJoinColumns = @JoinColumn(name = "personaje_id")
    )
    private List<Personaje> personajes;

}
