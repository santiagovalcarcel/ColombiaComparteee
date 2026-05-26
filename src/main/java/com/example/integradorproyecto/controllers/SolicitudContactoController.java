package com.example.integradorproyecto.controllers;

import com.example.integradorproyecto.entities.SolicitudContactoEntity;
import com.example.integradorproyecto.models.services.SolicitudContactoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/contactos")
public class SolicitudContactoController {

    @Autowired
    private SolicitudContactoService service;

    // LISTAR (ADMIN)
    @GetMapping
    public String listar(Model model){
        List<SolicitudContactoEntity> lista = service.findAll();
        model.addAttribute("contacto", lista);
        return "contacto/list";
    }

    // FILTRAR POR FINALIDAD
    @GetMapping("/filtrar")
    public String filtrar(@RequestParam String finalidad, Model model){
        model.addAttribute("contacto", service.findByFinalidad(finalidad));
        return "contacto/list";
    }

    // DETALLE
    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model){
        model.addAttribute("contacto", service.findById(id));
        return "contacto/detalle";
    }

    // ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id){
        service.delete(id);
        return "redirect:/contactos";
    }

    // FORM USUARIO
    @GetMapping("/form")
    public String form(Model model){
        model.addAttribute("contacto", new SolicitudContactoEntity());
        return "contacto/form";
    }

    // GUARDAR
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute SolicitudContactoEntity contacto){
        service.save(contacto);
        return "redirect:/contacto/form?success";
    }
}