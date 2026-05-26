package com.example.integradorproyecto.controllers;

import com.example.integradorproyecto.entities.TestimonioEntity;
import com.example.integradorproyecto.models.services.TestimonioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/testimonios")
public class TestimonioController {

    @Autowired
    private TestimonioService service;

    @GetMapping
    public String listar(Model model){

        model.addAttribute("testimonios", service.findAll());

        return "testimonios/list";
    }

    @GetMapping("/crear")
    public String crear(Model model){

        model.addAttribute("testimonio", new TestimonioEntity());

        return "testimonios/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute TestimonioEntity t){

        service.save(t);

        return "redirect:/testimonios";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model){

        TestimonioEntity testimonio = service.findById(id);

        model.addAttribute("testimonio", testimonio);

        return "testimonios/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id){

        service.delete(id);

        return "redirect:/testimonios";
    }

}