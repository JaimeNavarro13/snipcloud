package com.jaimenavarro.snipcloud.service;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class GeneradorCodigo {
    // Todos los caracteres que puede tener un código.
    private static final String CARACTERES = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    // Longitud del código que va a generar
    private static final int LONGITUD = 6;

    // El "dado" que nos da números al azar
    private final Random random = new Random();

    public String generar() {
        // Aquí vamos juntando los caracteres, uno a uno
        StringBuilder codigo = new StringBuilder();

        // Repetimos 6 veces
        for (int i = 0; i < LONGITUD; i++) {
            // 1. Elegimos una posición al azar dentro de CARACTERES
            int posicion = random.nextInt(CARACTERES.length());

            // 2. Cogemos el carácter que hay en esa posición
            char caracter = CARACTERES.charAt(posicion);

            // 3. Lo añadimos al código
            codigo.append(caracter);
        }
        // Convertimos el StringBuilder en un String y lo devolvemos
        return codigo.toString();
    }

    // Solo para probar
    public static void main(String[] args) {
        GeneradorCodigo generador = new GeneradorCodigo();
        System.out.println(generador.generar());
        System.out.println(generador.generar());
        System.out.println(generador.generar());
        System.out.println(generador.generar());
        System.out.println(generador.generar());
    }
}
