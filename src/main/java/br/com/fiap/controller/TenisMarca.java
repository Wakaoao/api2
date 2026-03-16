package br.com.fiap.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping()
public class TenisMarca {
    
    @GetMapping("asics")
    public String asics() {
        return "- Sky Elite FF MT 3 \n- Metarise 2\n- Gel Rocket 2";
    }

    @GetMapping("mizuno")
    public String mizuno() {
        return "- Wave Momentum 3\n- Wave Momentum Elite\n- Thunder Blade Z";
    }

}
