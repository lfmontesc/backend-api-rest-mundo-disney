package com.luismontes.projects.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@NoArgsConstructor //indicamos que genere un constructor vacio
@AllArgsConstructor //indicamos que genere el constructor con todos sus argumentos
@Getter
@Setter
@Builder
@ToString(exclude = "peliculaSeries")
@EqualsAndHashCode(exclude = "peliculaSeries")
@Entity //indicamos que nuestra clase es una entidad
@Table(name = "personajes")//indicamos que esta clase hace referencia a mi tabla de la base de datos
public class Personaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String imagen;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private Integer edad;

    private Double peso;

    @Column(length = 1000)
    private String historia;

    //UN PERSONAJE ESTA EN UNA O MUCHAS PELICULAS O SERIES
    @ManyToMany(mappedBy = "personajes", fetch = FetchType.LAZY)
    private List<PeliculaSeries> peliculaSeries;

}
