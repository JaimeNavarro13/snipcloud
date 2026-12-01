package com.jaimenavarro.snipcloud.controller;

import com.jaimenavarro.snipcloud.dto.CrearLinkRequest;
import com.jaimenavarro.snipcloud.model.Link;
import com.jaimenavarro.snipcloud.service.LinkService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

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
}