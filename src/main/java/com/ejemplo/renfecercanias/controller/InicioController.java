package com.ejemplo.renfecercanias.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.ejemplo.renfecercanias.repository.TrenRepository;

@Controller
public class InicioController {

    private final TrenRepository trenRepository;

    public InicioController(TrenRepository trenRepository) {
        this.trenRepository = trenRepository;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("trenes", trenRepository.obtenerTodos());
        return "index";
    }
}
