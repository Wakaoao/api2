package br.com.fiap.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping()
public class TenisFavorito {
    
    @GetMapping("favorito")
    public String favorito() {
        return "Asics Sky Elite FF MT 3!! :D";
    }

}
