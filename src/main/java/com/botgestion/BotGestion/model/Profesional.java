package com.botgestion.BotGestion.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity @Table(name = "profesional")
@Getter
@Setter

public class Profesional {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProfesional;

    @Column(name = "nombre_completo", nullable = false)
    private String nombreCompleto;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_oficio", nullable = false)
    private Oficio oficio;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_ciudad", nullable = false)
    private Ciudad ciudad;

    public Profesional(Long idProfesional, String nombreCompleto, Oficio oficio, Ciudad ciudad) {
        this.idProfesional = idProfesional;
        this.nombreCompleto = nombreCompleto;
        this.oficio = oficio;
        this.ciudad = ciudad;
    }


    public Profesional() {
    }

}