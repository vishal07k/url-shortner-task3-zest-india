package com.url.controller;

import com.url.service.UrlShortenerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api")
public class UrlController {

    private final UrlShortenerService service;

    public UrlController(UrlShortenerService service){
        this.service = service;
    }

    @PostMapping("/shorten")
    public String shorten(@RequestParam String url){
        String code = service.shorten(url);
        return "http://localhost:8080/" + code;
    }

    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code){
        String url = service.getlongUrl(code);

        if(url == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.status(302)
                .location(URI.create(url))
                .build();
    }
}
