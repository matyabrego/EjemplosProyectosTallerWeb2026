package com.tallerwebi.dominio;

import javax.persistence.*;
import java.util.Objects;

@Entity
public class Auto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*@Column(length = 50, nullable = false)
    private String modelo;*/
    @OneToOne
    private Modelo modelo;

    @Transient
    private String otroCampo; //no se guarda en la base de datos

    /*public void setModelo(String modelo) {
        this.modelo = modelo;
    }*/

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Auto auto = (Auto) o;
        return Objects.equals(id, auto.id) && Objects.equals(modelo, auto.modelo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, modelo);
    }

    public void setModelo(Modelo modelo) {
        this.modelo = modelo;
    }
}
