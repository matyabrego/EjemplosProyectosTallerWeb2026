package com.tallerwebi.presentacion;

import com.tallerwebi.dominio.ServicioCaja;
import com.tallerwebi.dominio.excepcion.NoHayCajasExistentes;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.IsEqual.equalTo;
import static org.hamcrest.text.IsEqualIgnoringCase.equalToIgnoringCase;
import static org.mockito.Mockito.*;

public class ControladorCajasTest {

    private ServicioCaja servicioCaja;
    private ControladorCajas controladorCajas;

    @BeforeEach
    public void init(){
        this.servicioCaja = mock(ServicioCaja.class);
        this.controladorCajas = new ControladorCajas(this.servicioCaja);
    }

    @Test
    public void dadoQueSePuedeConsultarCajasCuandoLasConsultoSinHaberAgregadoObtengoUnMensajeNoHayCajas(){

        //Peticion de tipo GET
        //Prepacion

        /*List<CajaDto> cajasDto = new ArrayList<>();
        when(servicioCaja.obtener()).thenReturn(cajasDto);*/
        doThrow(NoHayCajasExistentes.class).when(servicioCaja).obtener();

        //Ejecucion
        ModelAndView modelAndView =controladorCajas.mostrarCajas();

        //Verificacion
        assertThat(modelAndView.getViewName(), equalToIgnoringCase("cajas"));

        List<CajaDto> cajasDtoObtenidas = (List<CajaDto>)modelAndView.getModel().get("cajas");

        assertThat(cajasDtoObtenidas.size(), equalTo(0));
        assertThat(modelAndView.getModel().get("error").toString(), equalToIgnoringCase("No hay cajas."));

        //Peticion PUT, POST
    }

    @Test
    public void dadoQueExistenCajasCuandoLasConsultoSeMuestranTresCajas(){

        //Peticion de tipo GET
        List<CajaDto> cajasDto = new ArrayList<>();
        cajasDto.add(new CajaDto());
        cajasDto.add(new CajaDto());
        cajasDto.add(new CajaDto());
        when(servicioCaja.obtener()).thenReturn(cajasDto);
        //Prepacion

        //Ejecucion
        ModelAndView modelAndView =controladorCajas.mostrarCajas();

        //Verificacion
        assertThat(modelAndView.getViewName(), equalToIgnoringCase("cajas"));

        List<CajaDto> cajasDtoObtenidas = (List<CajaDto>)modelAndView.getModel().get("cajas");

        assertThat(cajasDtoObtenidas.size(), equalTo(3));
        assertThat(modelAndView.getModel().get("exito").toString(), equalToIgnoringCase("Hay cajas."));

    }
}
