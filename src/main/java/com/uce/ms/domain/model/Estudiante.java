package com.uce.ms.domain.model;



import java.util.ArrayList;
import java.util.List;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "estudiante")
public class Estudiante extends PanacheEntityBase {

    @Id
    @SequenceGenerator(
            name = "est_seq_gen",
            sequenceName = "est_seq",
            allocationSize = 1)
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "est_seq_gen")
    @Column(name = "est_id")
    private Integer id;

    @Column(name = "est_cedula", unique = true)
    private String cedula;

    @Column(name = "est_nombre")
    private String nombre;

    @ManyToMany(mappedBy = "estudiantes")
    private List<Materia> materias = new ArrayList<>();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Materia> getMaterias() {
        return materias;
    }

    public void setMaterias(List<Materia> materias) {
        this.materias = materias;
    }

    @Override
    public String toString() {
        return "Estudiante [id=" + id
                + ", cedula=" + cedula
                + ", nombre=" + nombre + "]";
    }

}