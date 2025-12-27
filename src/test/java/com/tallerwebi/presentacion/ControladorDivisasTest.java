package com.tallerwebi.presentacion;

import org.junit.jupiter.api.Test;
import org.springframework.web.servlet.ModelAndView;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.text.IsEqualIgnoringCase.equalToIgnoringCase;

public class ControladorDivisasTest {

    @Test
    public void debeRetornarLaVistaConversorYSolamenteElModeloConversorCuandoSeEjecutaElMetodoConvertir(){

        ControladorDivisas controladorDivisas = new ControladorDivisas();

        ModelAndView modelAndView = controladorDivisas.convertir();

        ConversorDTO conversor_esperado = new ConversorDTO(0.0, 0.0);

        assertThat(modelAndView.getViewName(), equalToIgnoringCase("conversor"));
        assertThat(modelAndView.getModel().get("conversor"), equalTo(conversor_esperado));
        assertThat(modelAndView.getModel().size(), is(1));
    }

    @Test
    public void debeRetornarLaVistaResultadoYSolamenteElValorConvertidoCaundoSeEjecutaElMetodoMostrarResultado(){
    }

    @Test
    public void debeRetornarLaVistaErrorYElTextoOcurrioUnErrorCuandoSeRecibeUnValorNegativoParaCovertir(){
        //hay que crear otra vista
    }
}
