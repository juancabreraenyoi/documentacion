package com.documentacion.relacionUnoaUno;

import jakarta.persistence.*;

@Entity
@Table(name = "pasaportes")
public class Pasaporte {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "numero")
    private String numero;

    @OneToOne(mappedBy = "pasaporte")
    private Persona persona;
}
