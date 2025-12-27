package com.tallerwebi.TDD;

import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.text.IsEqualIgnoringCase.equalToIgnoringCase;


public class ValidarContraseñaTest {

    @Test
    public void debeDevolverINVALIDA_cuandoLaContraseñaTieneMenosde8Caracteres() {

        String contraseñaDe3Caracteres = "abc";
        String fortalezaDeLaContraseña = ValidarContraseña.validarFortaleza(contraseñaDe3Caracteres);

        assertThat(fortalezaDeLaContraseña, equalToIgnoringCase("INVALIDA"));
    }

    @Test
    public void debeDevolverDEBIL_cuandoLaContraseñaTiene8Caracteres() {

        String contraseñaDe8Caracteres = "abcdefgh";
        String fortalezaDeLaContraseña = ValidarContraseña.validarFortaleza(contraseñaDe8Caracteres);

        assertThat(fortalezaDeLaContraseña, equalToIgnoringCase("DEBIL"));
    }

    @Test
    public void debeDevolverMEDIANA_cuandoLaContraseñaTiene4CaracteresYUnArrobaEspecial() {

        String contraseñaDe8Caracteres = "abc@";
        String fortalezaDeLaContraseña = ValidarContraseña.validarFortaleza(contraseñaDe8Caracteres);

        assertThat(fortalezaDeLaContraseña, equalToIgnoringCase("MEDIANA"));
    }

    @Test
    public void debeDevolverFUERTE_cuandoLaContraseñaTiene4NumerosUnArrobay3Letras(){
        String contraseñaDe8Caracteres = "1234@abc";
        String fortalezaDeLaContraseña = ValidarContraseña.validarFortaleza(contraseñaDe8Caracteres);

        assertThat(fortalezaDeLaContraseña, equalToIgnoringCase("FUERTE"));
    }
}