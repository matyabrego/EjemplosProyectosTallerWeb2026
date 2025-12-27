package com.tallerwebi.presentacion;

import com.tallerwebi.dominio.ServicioLogin;
import com.tallerwebi.dominio.ServicioUsuario1;
import com.tallerwebi.dominio.ServicioUsuario1Impl;
import com.tallerwebi.dominio.excepcion.UsuarioExistente;
import org.junit.jupiter.api.Test;
import org.springframework.web.servlet.ModelAndView;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.text.IsEqualIgnoringCase.equalToIgnoringCase;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ControladorRegistroTest {

    ServicioUsuario1 servicioUsuario1 = mock(ServicioUsuario1Impl.class);
    ControladorRegistro controladorRegistro = new ControladorRegistro(servicioUsuario1);

    @Test
    public void siExisteEmailYPasswordElRegistroEsExitoso(){

        givenNoExisteUsuario();

        ModelAndView modelAndView = whenRegistroUsuario("matias@gmail.com");

        thenElRegistroEsExitoso(modelAndView);

    }

    private void givenNoExisteUsuario() {
    }

    private ModelAndView whenRegistroUsuario(String email) {

        ModelAndView modelAndView = controladorRegistro.registrar(email);

        return modelAndView;
    }


    private void thenElRegistroEsExitoso(ModelAndView modelAndView) {
        assertThat(modelAndView.getViewName(), equalToIgnoringCase("redirect:/login"));
    }

    @Test
    public void siElEmailEstaVacioElRegistroFalla(){

        givenNoExisteUsuario();

        String emailVacio = "";
        ModelAndView modelAndView = whenRegistroUsuario(emailVacio);

        thenElRegistroFalla(modelAndView, "El email no puede estar vacio");
    }

    private void thenElRegistroFalla(ModelAndView modelAndView, String mensaje) {

        assertThat(modelAndView.getViewName(), equalToIgnoringCase("registro"));
        assertThat(modelAndView.getModel().get("error").toString(), equalToIgnoringCase(mensaje));
    }

    @Test
    public void silosPasswordSonDistintosElRegistroFalla(){
    }

    @Test
    public void siExisteUsuarioConEmailDelRegistroElRegistroFalla(){

        when(servicioUsuario1.registrar("matias@gmail.com", "")).thenThrow(UsuarioExistente.class);
        
        ModelAndView modelAndView = whenRegistroUsuario("matias@gmail.com");

        thenElRegistroFalla(modelAndView, "El usuario ya existe");
    }
}
