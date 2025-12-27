package com.tallerwebi.TDD;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.equalToIgnoringCase;

public class FabricaDePastasTest {

    public static final int CANTIDAD_DOS = 2;
    private FabricaDePastas fabricaDePastas;

    @BeforeEach
    public void inicializacion(){

        this.fabricaDePastas = new FabricaDePastas();
    }

    @Test
    public void test(){

        //PREPARACION

        //EJECUCION: ejecutar el metodo correspondiente al test

        //VERIFICACION: Hamcrest

        //Escribimos un test y falla. Agregamos el codigo productivo necesario para que el test pase o corra. Refactor.

    }

    @Test
    public void dadoQueExisteUnaFabricaDePastasCuandoAgregoUnaPastaEntoncesMeDevuelveVerdadero(){

        //PREPARACION
        Pasta pasta = new Pasta(1L);

        //EJECUCION
        Boolean pastaAgregada = this.fabricaDePastas.agregar(pasta);

        //VALIDACION -> Hamcrest
        //assertTrue(pastaAgregada), assertFalse(pastaAgregada), assertNotNull(pastaAgregada)

        //QUE EVALUAMOS, COMO LO COMPARAMOS
        assertThat(pastaAgregada, equalTo(true));

    }

    @Test
    public void dadoQueExisteUnaFabricaDePastasConDosPastasCuandoObtengoLasPastasDisponiblesEntoncesMeDevuelveUnaColeccionConEsasDosPastas(){

        //PREPARACION
        Pasta pasta = new Pasta(1L);
        Pasta segundaPasta = new Pasta(2L);
        this.dadoQueExistenDosPastasEnLaFabricaDePastas(pasta, segundaPasta);

        //EJECUCION
        List<Pasta> pastasDisponibles = this.fabricaDePastas.obtener();

        //VALIDACION -> Hamcrest
        this.entoncesEnLaColeccionExistenEsasDosPastas(pastasDisponibles, pasta, segundaPasta);

    }
    @Test
    public void dadoQueExisteUnaFabricaDePastasConDosPastasCuandoObtengoUnaPastaExistentePorSuIdEntoncesObtengoLaPastaDeEseId(){

        //PREPARACION
        Long id = 1L;
        Pasta pasta = new Pasta(id);
        this.fabricaDePastas.agregar(pasta);

        //EJECUCUION
        Pasta pastaObtenida = this.fabricaDePastas.obtener(id);

        //VERIFICACION
        assertThat(pastaObtenida.getId(), equalTo(id));

    }

    @Test
    public void dadoQueExisteUnaFabricaDePastasConDosPastasCuandoObtengoUnaPastaInexistentePorSuIdEntoncesObtengoNull(){

        //PREPARACION
        Long id = 1L;
        Pasta pasta = new Pasta(id);
        this.fabricaDePastas.agregar(pasta);

        //EJECUCUION
        Pasta pastaObtenida = this.fabricaDePastas.obtener(id);

        //VERIFICACION
        assertThat(pastaObtenida.getId(), equalTo(id));

    }

    @Test
    public void dadoQueExisteUnaFabricaDePastasConUnaPastaCuandoModificoSuNombreMeDevuelveVerdadero(){

        //PREPARACION
        Long id = 1L;
        String nuevoNombre = "Moñitos";
        Pasta pasta = new Pasta();
        pasta.setId(id);
        pasta.setNombre("Ravioles");
        this.fabricaDePastas.agregar(pasta);

        //EJECUCION
        Boolean pastaModificada = this.fabricaDePastas.modificar(id, nuevoNombre);

        //VERIFICACION
        Pasta pastaObtenida = this.fabricaDePastas.obtener(id);
        assertThat(pastaModificada, equalTo(true));
        assertThat(pastaObtenida.getNombre(), equalToIgnoringCase(nuevoNombre));
    }

    private void entoncesEnLaColeccionExistenEsasDosPastas(List<Pasta> pastasDisponibles, Pasta pasta, Pasta segundaPasta) {

        assertThat(pastasDisponibles.size(), equalTo(CANTIDAD_DOS));
        assertThat(pastasDisponibles.get(0).getId(), equalTo(pasta.getId()));
        assertThat(pastasDisponibles.get(1).getId(), equalTo(segundaPasta.getId()));
    }

    private void dadoQueExistenDosPastasEnLaFabricaDePastas(Pasta pasta, Pasta segundaPasta) {

        fabricaDePastas.agregar(pasta);
        fabricaDePastas.agregar(segundaPasta);
    }
}
