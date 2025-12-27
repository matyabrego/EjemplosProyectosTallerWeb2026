package com.tallerwebi.presentacion;

import com.tallerwebi.dominio.Jugador;
import com.tallerwebi.dominio.Posiciones;

import java.util.ArrayList;
import java.util.List;

public class JugadorDto {

    private String nombre;
    private Posiciones posicion;
    private Integer numero;

    public JugadorDto() {
        this.nombre = "";
        this.posicion = Posiciones.DEFENSOR;
        this.numero = null;
    }

    public JugadorDto(Jugador jugador) {
        this.nombre = jugador.getNombre();
        this.posicion = jugador.getPosicion();
        this.numero = jugador.getNumero();
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPosicion(Posiciones posicion) {
        this.posicion = posicion;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getNombre() {
        return nombre;
    }

    public Integer getNumero() {
        return numero;
    }

    public Posiciones getPosicion() {
        return posicion;
    }

    public Jugador obtenerEntidad() {
        return new Jugador(this.nombre, this.posicion, this.numero);
    }

    public static List<JugadorDto> obtenerEntidades(List<Jugador> jugadores) {

        List<JugadorDto> jugadoresDto = new ArrayList<>();
        for (Jugador jugador : jugadores) {
            jugadoresDto.add(new JugadorDto(jugador));
        }
        return jugadoresDto;
    }
}
