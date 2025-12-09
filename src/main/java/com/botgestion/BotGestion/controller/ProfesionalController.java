package com.botgestion.BotGestion.controller;
import com.botgestion.BotGestion.model.Profesional;
import com.botgestion.BotGestion.service.GestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/profesionales")
public class ProfesionalController {

    @Autowired
    private GestionService gestionService;

    @PostMapping
    public ResponseEntity<Profesional> crearProfesional(@RequestBody Profesional profesional) {

        if (profesional == null || profesional.getOficio() == null || profesional.getCiudad() == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        try {
            Profesional nuevoProfesional = gestionService.guardarProfesional(profesional);

            return new ResponseEntity<>(nuevoProfesional, HttpStatus.CREATED);

        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}