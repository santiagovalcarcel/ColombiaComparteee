package com.example.integradorproyecto.controllers;

import com.example.integradorproyecto.entities.NoticiaEntity;
import com.example.integradorproyecto.models.services.NoticiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/noticias")
public class NoticiaController {

    @Autowired
    private NoticiaService service;

    @GetMapping
    public String listar(Model model){
        model.addAttribute("noticias", service.findAll());
        return "noticias/list";
    }

    // FILTRAR POR ESTADO
    @GetMapping("/filtrar")
    public String filtrar(@RequestParam String estado, Model model){
        model.addAttribute("noticias", service.findByEstado(estado));
        return "noticias/list";
    }

    @GetMapping("/crear")
    public String crear(Model model){
        model.addAttribute("noticia", new NoticiaEntity());
        return "noticias/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute NoticiaEntity n){
        service.save(n);
        return "redirect:/noticias";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model){
        model.addAttribute("noticia", service.findById(id));
        return "noticias/form";
    }

    @GetMapping("/ver/{id}")
    public String ver(@PathVariable Long id, Model model){

        model.addAttribute("noticia", service.findById(id));

        return "noticias/ver";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id){
        service.delete(id);
        return "redirect:/noticias";
    }
}