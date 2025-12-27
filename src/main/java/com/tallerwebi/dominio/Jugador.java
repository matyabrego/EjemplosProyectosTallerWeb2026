package com.tallerwebi.dominio;

import javax.persistence.*;
import java.util.Objects;

@Entity
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private Integer numero;
    private Posiciones posicion;

    public Jugador() {
    }

    public Jugador(String nombre, Posiciones posicion, Integer numero) {
        this.nombre = nombre;
        this.posicion = posicion;
        this.numero = numero;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public void setPosicion(Posiciones posicion) {
        this.posicion = posicion;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Jugador jugador = (Jugador) o;
        return Objects.equals(id, jugador.id) && Objects.equals(nombre, jugador.nombre) && Objects.equals(numero, jugador.numero) && posicion == jugador.posicion;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nombre, numero, posicion);
    }

    public String getNombre() {
        return nombre;
    }

    public Posiciones getPosicion() {
        return posicion;
    }

    public Integer getNumero() {
        return numero;
    }
}
