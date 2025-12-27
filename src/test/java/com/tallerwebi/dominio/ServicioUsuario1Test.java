package com.tallerwebi.dominio;

import com.tallerwebi.dominio.excepcion.PasswordLongitudIncorrecta;
import com.tallerwebi.infraestructura.RepositorioUsuario1Impl;
import org.junit.jupiter.api.Test;


import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.nullValue;
import static org.hamcrest.core.IsNull.notNullValue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class ServicioUsuario1Test {

    RepositorioUsuario1 repositorioUsuario1 = mock(RepositorioUsuario1Impl.class);
    ServicioUsuario1 servicioUsuario = new ServicioUsuario1Impl(repositorioUsuario1);

    @Test
    public void siExisteEmailYPasswordElRegistroEsExitoso(){

        Usuario usuarioCreado = whenRegistroUsuario("matias@gmail.com", "12345");

        thenElRegistroEsExitoso(usuarioCreado);
    }

        private Usuario whenRegistroUsuario(String email, String password) {

        Usuario usuarioCreado = servicioUsuario.registrar(email, password);
        return usuarioCreado;
    }

    private void thenElRegistroEsExitoso(Usuario usuarioCreado) {

        assertThat(usuarioCreado, notNullValue());
        verify(repositorioUsuario1, times(1)).guardar(usuarioCreado);
    }

    @Test
    public void siLaPasswordTieneMenosDe5CaracteresElRegistroFalla(){

        //Usuario usuarioCreado = whenRegistroUsuario("matias@gmail.com", "123");
        assertThrows(PasswordLongitudIncorrecta.class, ()->  whenRegistroUsuario("matias@gmail.com", "123"));
        //thenElRegistroFalla(usuarioCreado);
    }

    private void thenElRegistroFalla(Usuario usuarioCreado) {

        assertThat(usuarioCreado, nullValue());
    }

    @Test
    public void siYaExisteUsuarioConElmismoEmailElRegistroFalla(){
        
        givenExisteUsuarioConElmismoEmail("matias@gmail.com", "12345");

        when(repositorioUsuario1.buscar("matias@gmail.com")).thenReturn(new Usuario());
        
        Usuario usuarioCreado = whenRegistroUsuario("matias@gmail.com", "12345");

        thenElRegistroFalla(usuarioCreado);
    }

    private void givenExisteUsuarioConElmismoEmail(String email, String password) {

        whenRegistroUsuario(email, password);
    }
}
