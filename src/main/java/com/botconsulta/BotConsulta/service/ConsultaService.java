package com.botconsulta.BotConsulta.service;
import com.botconsulta.BotConsulta.model.Profesional;
import com.botconsulta.BotConsulta.repository.ProfesionalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ConsultaService {

    @Autowired
    private ProfesionalRepository profesionalRepository;

    public List<Profesional> buscarCombinado(String oficio, String ciudad) {

        boolean tieneOficio = oficio != null && !oficio.isBlank();
        boolean tieneCiudad = ciudad != null && !ciudad.isBlank();

        if (tieneOficio && tieneCiudad) {
            return profesionalRepository.findByOficioAndCiudadQuery(oficio, ciudad);
        }

        if (tieneOficio) {
            return profesionalRepository.findByOficioQuery(oficio);
        }

        if (tieneCiudad) {
            return profesionalRepository.findByCiudadQuery(ciudad);
        }

        return List.of();
    }
    public List<Profesional> listarTodos() {
        return profesionalRepository.findAll();
    }
}