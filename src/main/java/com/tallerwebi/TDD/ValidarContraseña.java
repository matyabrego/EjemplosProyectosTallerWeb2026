package com.tallerwebi.TDD;

public class ValidarContraseña {

    public static String validarFortaleza(String contraseña) {

        /*if (contraseña.length() < 8) {
            if(contraseña.contains("@"))
                return "MEDIANA";
            else
                return "INVALIDA";
        } else {
            Integer largo = contraseña.length();
            Integer cantidadDeNumeros = contarNumeros(contraseña);
            Integer cantidadDeCarateresEspeciales = contarCaracteresEspeciales(contraseña);

            if(largo >= 8 && cantidadDeCarateresEspeciales >= 1 && cantidadDeNumeros >= 4)
                return "FUERTE";
            return "DEBIL";
        }*/

        // 1. INVALIDA: si tiene menos de 8 caracteres y no contiene '@'
        if (contraseña == null || contraseña.isEmpty()) {
            return "INVALIDA";
        }

        if (contraseña.length() < 8 && !contraseña.contains("@")) {
            return "INVALIDA";
        }

        // Variables de ayuda
        Integer largo = contraseña.length();
        Integer cantidadDeNumeros = contarNumeros(contraseña);
        Integer cantidadDeCaracteresEspeciales = contarCaracteresEspeciales(contraseña);

        // 2. FUERTE: 8+ caracteres, al menos 1 especial y 4 números
        if (largo >= 8 && cantidadDeCaracteresEspeciales >= 1 && cantidadDeNumeros >= 4) {
            return "FUERTE";
        }

        // 3. MEDIANA: menos de 8 pero contiene un '@' (según tu lógica actual)
        if (largo < 8 && contraseña.contains("@")) {
            return "MEDIANA";
        }

        // 4. DEBIL: por descarte, si no entró en los anteriores casos
        return "DEBIL";
    }

    private static int contarNumeros(String contraseña) {
        int contador = 0;
        for (char c : contraseña.toCharArray()) {
            if (Character.isDigit(c)) {
                contador++;
            }
        }
        return contador;
    }

    private static int contarCaracteresEspeciales(String contraseña) {
        int contador = 0;
        for (char c : contraseña.toCharArray()) {
            if (!Character.isLetterOrDigit(c)) {
                contador++;
            }
        }
        return contador;
    }
}