package com.documentacion.relacionUnoaMuchos;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "departamento")
public class Departamento {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "nombre")
    private String nombre;

    @OneToMany(mappedBy = "departamento",cascade = CascadeType.ALL)
    private Set<Empleado> empleados = new HashSet<>();

}
