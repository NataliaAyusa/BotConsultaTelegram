package com.botgestion.BotGestion.service;
import com.botgestion.BotGestion.model.Profesional;
import com.botgestion.BotGestion.model.Oficio;
import com.botgestion.BotGestion.model.Ciudad;
import com.botgestion.BotGestion.repository.ProfesionalRepository;
import com.botgestion.BotGestion.repository.OficioRepository;
import com.botgestion.BotGestion.repository.CiudadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GestionService {

    @Autowired
    private ProfesionalRepository profesionalRepository;
    @Autowired
    private OficioRepository oficioRepository;
    @Autowired
    private CiudadRepository ciudadRepository;
    @Transactional
    public Profesional guardarProfesional(Profesional profesional) {

        Oficio oficioGestionado;
        Ciudad ciudadGestionada;

        String nombreOficio = profesional.getOficio() != null ? profesional.getOficio().getNombreOficio() : null;
        if (nombreOficio == null || nombreOficio.trim().isEmpty()) {
            throw new IllegalArgumentException("El oficio es obligatorio.");
        }

        oficioGestionado = oficioRepository.findByNombreOficio(nombreOficio)
                .orElseGet(() -> {
                    Oficio nuevoOficio = new Oficio();
                    nuevoOficio.setNombreOficio(nombreOficio);
                    return oficioRepository.save(nuevoOficio);
                });

        String nombreCiudad = profesional.getCiudad() != null ? profesional.getCiudad().getNombreCiudad() : null;
        if (nombreCiudad == null || nombreCiudad.trim().isEmpty()) {
            throw new IllegalArgumentException("La ciudad es obligatoria.");
        }

        ciudadGestionada = ciudadRepository.findByNombreCiudad(nombreCiudad)
                .orElseGet(() -> {
                    Ciudad nuevaCiudad = new Ciudad();
                    nuevaCiudad.setNombreCiudad(nombreCiudad);
                    return ciudadRepository.save(nuevaCiudad);
                });

        profesional.setOficio(oficioGestionado);
        profesional.setCiudad(ciudadGestionada);

        return profesionalRepository.save(profesional);

    }

    @Transactional
    public void eliminarProfesional(Long id) {
        profesionalRepository.deleteById(id);
    }
}