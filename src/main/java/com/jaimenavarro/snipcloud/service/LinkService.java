package com.jaimenavarro.snipcloud.service;

import com.jaimenavarro.snipcloud.model.Link;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class LinkService {

    // Aquí guardamos los enlaces: código → Link
    private final Map<String, Link> enlaces = new HashMap<>();

    // El generador, que nos lo dará Spring
    private final GeneradorCodigo generador;

    // Spring ve que necesitamos un GeneradorCodigo y nos lo pasa aquí
    public LinkService(GeneradorCodigo generador) {
        this.generador = generador;
    }

    public Link crear(String urlOriginal) {
        // 1. Generar un código con el generador
        String codigo = generador.generar();

        // 2. Crear un Link nuevo con ese código y la urlOriginal
        Link link = new Link(codigo, urlOriginal);

        // 3. Guardarlo en el Map (la clave es el código)
        enlaces.put(codigo, link);

        // 4. Devolver el Link
        return link;
    }

    public Optional<Link> buscar(String codigo) {
        return Optional.ofNullable(enlaces.get(codigo));
    }
}