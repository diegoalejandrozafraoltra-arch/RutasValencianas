package org.example;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;


@Getter
@Entity
@ToString
@Table(name = "excursiones")
public class Excursion {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "duracionHoras", nullable = false)
    private Integer duracionHoras;

    @Column(name = "precio", nullable = false)
    private Double precio;

    @Column(name = "dificultad", nullable = false, length = 20)
    private String dificultad;

    @Embedded
    private PuntoEncuentro puntoEncuentro;

    protected Excursion() {}

    public Excursion(String nombre, Integer duracionHoras, Double precio, String dificultad, PuntoEncuentro puntoEncuentro) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
        this.precio = precio;
        this.dificultad = dificultad;
        this.puntoEncuentro = puntoEncuentro;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }
}
