package com.botgestion.BotGestion.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "oficio")
@Getter
@Setter
@NoArgsConstructor

public class Oficio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_oficio")
    private Long idOficio;

    @Column(name = "nombre_oficio", unique = true, nullable = false)
    private String nombreOficio;
}