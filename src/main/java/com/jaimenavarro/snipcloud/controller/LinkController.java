package com.jaimenavarro.snipcloud.controller;

import com.jaimenavarro.snipcloud.dto.CrearLinkRequest;
import com.jaimenavarro.snipcloud.model.Link;
import com.jaimenavarro.snipcloud.service.LinkService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.net.URI;

@RestController
public class LinkController {

    private final LinkService linkService;

    public LinkController(LinkService linkService) {
        this.linkService = linkService;
    }

    @PostMapping("/api/links")
    public Link crear(@RequestBody CrearLinkRequest request) {
        return linkService.crear(request.url());
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<Void> redirigir(@PathVariable String codigo) {
        Optional<Link> link = linkService.buscar(codigo);

        if (link.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(link.get().getUrlOriginal()))
                .build();
    }
}